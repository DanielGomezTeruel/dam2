package org.example.springito.ui.controllers;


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
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final SendCodeUseCase sendCodeUseCase;


    public AuthController(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, UserExistsByUsernameUseCase userExistsByUsernameUseCase, PasswordEncoder encoder, UsuarioMapper usuarioMapper, SendCodeUseCase sendCodeUseCase) {
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.userExistsByUsernameUseCase = userExistsByUsernameUseCase;
        this.encoder = encoder;
        this.usuarioMapper = usuarioMapper;
        this.sendCodeUseCase = sendCodeUseCase;
    }


    @PostMapping("/login")
    public ResponseEntity<Usuario> login (@RequestBody LoginRequest request, HttpSession session){
        Optional<Usuario> usuario = loginUseCase.login(request.username(), request.password(), session);

        return usuario.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.UNAUTHORIZED));

    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> register(@RequestBody RegistroRequest request) {

        if (userExistsByUsernameUseCase.existsByUsername(request.username())) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        String hashedPassword = encoder.encode(request.password());

        SecureRandom sr =  new SecureRandom();
        byte[] bytes = new byte[16];
        sr.nextBytes(bytes);
        String codigoActivacionSecure = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);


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

        return new ResponseEntity<>(usuarioGuardado,HttpStatus.CREATED);
    }
}
