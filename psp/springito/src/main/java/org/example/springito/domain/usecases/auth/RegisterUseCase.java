package org.example.springito.domain.usecases.auth;

import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.domain.model.Usuario;
import org.springframework.stereotype.Service;

@Service
public class RegisterUseCase {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public RegisterUseCase(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    public Usuario registerUsuario(Usuario usuario){
        return usuarioMapper.toModel(usuarioRepository.save(usuarioMapper.toEntity(usuario)));
    }
}
