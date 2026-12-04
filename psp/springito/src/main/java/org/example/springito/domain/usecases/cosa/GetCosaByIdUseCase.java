package org.example.springito.domain.usecases.cosa;

import org.example.springito.data.CosaRepository;
import org.example.springito.domain.model.Cosa;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetCosaByIdUseCase {


    private final CosaRepository cosaRepository;

    public GetCosaByIdUseCase(CosaRepository cosaRepository) {
        this.cosaRepository = cosaRepository;
    }

    public Optional<Cosa> getCosaById(int id) {
        return cosaRepository.findById(id);
    }

}