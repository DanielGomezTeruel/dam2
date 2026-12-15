package org.example.springito.data.mappers;


import org.example.springito.data.modelo.UsuarioEntity;
import org.example.springito.domain.model.Usuario;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toModel(UsuarioEntity entity);

    UsuarioEntity toEntity(Usuario usuario);

    List<Usuario> toModelList(List<UsuarioEntity> entities);
}
