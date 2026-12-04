package org.example.springito.domain.usecases.cosa;

import org.example.springito.data.CosaRepository;
import org.example.springito.domain.model.Cosa;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllCosasUseCase {


    private final CosaRepository cosaRepository;

    public GetAllCosasUseCase(CosaRepository cosaRepository) {
        this.cosaRepository = cosaRepository;
    }

    public List<Cosa> getAll() {
        return cosaRepository.findAll();
    }

}