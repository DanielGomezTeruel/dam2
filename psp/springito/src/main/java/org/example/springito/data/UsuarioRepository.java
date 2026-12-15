package org.example.springito.data;

import org.example.springito.data.modelo.UsuarioEntity;
import org.example.springito.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    Optional<UsuarioEntity> findByUsername(String username);
    boolean existsByUsername(String username);

    Optional<UsuarioEntity> findByCodigoActivacion(String codigo);
}
