package org.example.springito.domain.usecases.auth;

import jakarta.servlet.http.HttpSession;
import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.data.modelo.UsuarioEntity;
import org.example.springito.domain.model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginUseCase {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    public LoginUseCase(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<Usuario> login(String username, String password, HttpSession session) {
        Optional<UsuarioEntity> usuario = usuarioRepository.findByUsername(username);


        if (usuario.isPresent()&&usuario.get().getActivado()&& passwordEncoder.matches(password, usuario.get().getPassword())) {
            session.setAttribute("usuario", usuario);
            return Optional.ofNullable(usuarioMapper.toModel(usuario.get()));
        }

        return Optional.empty();
    }
}
