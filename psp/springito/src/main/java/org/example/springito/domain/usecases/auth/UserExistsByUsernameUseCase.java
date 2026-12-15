package org.example.springito.domain.usecases.auth;

import org.example.springito.data.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UserExistsByUsernameUseCase {
    private final UsuarioRepository usuarioRepository;

    public UserExistsByUsernameUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public boolean existsByUsername(String name){
        return usuarioRepository.existsByUsername(name);
    }
}
