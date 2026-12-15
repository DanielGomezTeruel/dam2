package org.example.springito.domain.usecases.auth;

import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.modelo.UsuarioEntity;
import org.springframework.stereotype.Service;

@Service
public class RegisterUseCase {
    private final UsuarioRepository usuarioRepository;

    public RegisterUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioEntity registerUsuario(UsuarioEntity usuario){
        return usuarioRepository.save(usuario);
    }
}
