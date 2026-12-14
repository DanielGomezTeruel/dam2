package org.example.springito.data.mappers;


import org.example.springito.data.modelo.CosaEntity;
import org.example.springito.domain.model.Cosa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CosaMapper {

    Cosa toModel(CosaEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nombreHash", ignore = true)
    CosaEntity toEntity(Cosa cosa);

    List<Cosa> toModelList(List<CosaEntity> entities);
}
