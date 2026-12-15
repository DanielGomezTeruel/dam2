package org.example.springito.ui.controllers;

import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpSession;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.domain.model.Usuario;
import org.example.springito.domain.usecases.auth.LoginUseCase;
import org.example.springito.domain.usecases.auth.RegisterUseCase;
import org.example.springito.domain.usecases.auth.SendCodeUseCase;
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

import java.security.SecureRandom;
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
    private final SendCodeUseCase sendCodeUseCase;


    public AuthController(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, UserExistsByUsernameUseCase userExistsByUsernameUseCase, PasswordEncoder encoder, UsuarioMapper usuarioMapper, JavaMailSender mailSender, SendCodeUseCase sendCodeUseCase) {
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.userExistsByUsernameUseCase = userExistsByUsernameUseCase;
        this.encoder = encoder;
        this.usuarioMapper = usuarioMapper;
        this.mailSender = mailSender;
        this.sendCodeUseCase = sendCodeUseCase;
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


        SecureRandom sr =  new SecureRandom();
        byte [] secure = new byte[16];
        sr.nextBytes(secure);
        String codigoActivacionSecure = new String(Base64.getUrlEncoder().encode(secure));

        Usuario nuevoUsuario = new Usuario(
                null,
                request.username(),
                hashedPassword,
                request.email(),
                request.name(),
                codigoActivacionSecure,
                false
        );

        sendCodeUseCase.enviarEmailActivacion(nuevoUsuario.email(), nuevoUsuario.name(), nuevoUsuario.codigoActivacion());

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
