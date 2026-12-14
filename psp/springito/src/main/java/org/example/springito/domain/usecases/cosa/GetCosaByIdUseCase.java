package org.example.springito.domain.usecases.cosa;

import org.example.springito.data.CosaRepository;
import org.example.springito.data.mappers.CosaMapper;
import org.example.springito.data.modelo.CosaEntity;
import org.example.springito.domain.model.Cosa;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetCosaByIdUseCase {


    private final CosaRepository cosaRepository;
    private final CosaMapper cosaMapper;

    public GetCosaByIdUseCase(CosaRepository cosaRepository, CosaMapper cosaMapper) {
        this.cosaRepository = cosaRepository;
        this.cosaMapper = cosaMapper;
    }

    public Optional<Cosa> getCosaById(Long id) {
        Optional<CosaEntity> cosaEntity = cosaRepository.findById(id);

        return cosaEntity.map(cosaMapper::toModel);

    }

}