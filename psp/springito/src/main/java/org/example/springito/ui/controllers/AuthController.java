package org.example.springito.ui.controllers;

import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpSession;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.domain.model.Usuario;
import org.example.springito.domain.usecases.auth.LoginUseCase;
import org.example.springito.domain.usecases.auth.RegisterUseCase;
import org.example.springito.domain.usecases.auth.UserExistsByUsernameUseCase;
import org.example.springito.ui.model.LoginRequest;
import org.example.springito.ui.model.RegistroRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;
    private final UserExistsByUsernameUseCase userExistsByUsernameUseCase;
    private final PasswordEncoder encoder;
    private final UsuarioMapper usuarioMapper;
    private final JavaMailSender mailSender;
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);


    public AuthController(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, UserExistsByUsernameUseCase userExistsByUsernameUseCase, PasswordEncoder encoder, UsuarioMapper usuarioMapper, JavaMailSender mailSender) {
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.userExistsByUsernameUseCase = userExistsByUsernameUseCase;
        this.encoder = encoder;
        this.usuarioMapper = usuarioMapper;
        this.mailSender = mailSender;
    }

    @GetMapping("/testMail")
    public void testMail(){
        try
        {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setTo("example@gmail.com");
            helper.setSubject("Activación de cuenta - Sistema");
            helper.setText("hola estoy probando mailhog", false);
            mailSender.send(mensaje);
        } catch (Exception e) {
            log.error("Error al enviar correo a {}", "destinatario", e);
            System.err.println("Error al enviar correo: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody LoginRequest request, HttpSession session){
        Optional<Usuario> usuario = loginUseCase.login(request.username(), request.password(), session);


        if (usuario.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Login exitoso");
            response.put("usuario", Map.of(
                    "id", usuario.get().id(),
                    "username", usuario.get().username()
            ));
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("success", false, "message", "Credenciales inválidas"));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistroRequest request) {
        if (userExistsByUsernameUseCase.existsByUsername(request.username())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", "El username ya existe"));
        }

        String hashedPassword = encoder.encode(request.password());

        Usuario nuevoUsuario = new Usuario(
                null,
                request.username(),
                hashedPassword,
                request.email(),
                request.name(),
                "",
                false
        );


        Usuario usuarioGuardado = usuarioMapper.toModel(registerUseCase.registerUsuario(usuarioMapper.toEntity(nuevoUsuario)));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "success", true,
                        "message", "Usuario registrado exitosamente",
                        "usuario", Map.of(
                                "id", usuarioGuardado.id(),
                                "username", usuarioGuardado.username(),
                                "email", usuarioGuardado.email(),
                                "name", usuarioGuardado.name()
                        )
                ));
    }
}
