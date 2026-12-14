package org.example.springito.domain.usecases.cosa;

import org.example.springito.data.CosaRepository;
import org.example.springito.data.mappers.CosaMapper;
import org.example.springito.domain.model.Cosa;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllCosasUseCase {


    private final CosaRepository cosaRepository;
    private final CosaMapper cosaMapper;

    public GetAllCosasUseCase(CosaRepository cosaRepository, CosaMapper cosaMapper) {
        this.cosaRepository = cosaRepository;
        this.cosaMapper = cosaMapper;
    }

    public List<Cosa> getAll() {
        return cosaMapper.toModelList(cosaRepository.findAll());
    }

}