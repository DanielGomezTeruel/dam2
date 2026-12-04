package org.example.springito.domain.usecases.cosa;


import org.example.springito.data.CosaRepository;
import org.example.springito.domain.model.Cosa;
import org.springframework.stereotype.Service;

@Service
public class AddCosaUseCase {


    private final CosaRepository cosaRepository;

    public AddCosaUseCase(CosaRepository cosaRepository) {
        this.cosaRepository = cosaRepository;
    }

    public Cosa newCosa(Cosa cosa) {
        return cosaRepository.save(cosa);
    }

}
