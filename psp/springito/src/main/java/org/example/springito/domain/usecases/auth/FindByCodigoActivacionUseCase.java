package org.example.springito.domain.usecases.auth;

import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.domain.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FindByCodigoActivacionUseCase {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public FindByCodigoActivacionUseCase(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    public Optional<Usuario> findByCodigoActivacion(String code){
        return usuarioRepository.findByCodigoActivacion(code).map(usuarioMapper::toModel);
    }
}

