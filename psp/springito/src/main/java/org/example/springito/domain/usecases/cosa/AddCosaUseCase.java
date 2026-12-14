package org.example.springito.domain.usecases.cosa;


import org.example.springito.data.CosaRepository;
import org.example.springito.data.mappers.CosaMapper;
import org.example.springito.data.modelo.CosaEntity;
import org.example.springito.domain.model.Cosa;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AddCosaUseCase {


    private final CosaRepository cosaRepository;
    private final CosaMapper cosaMapper;
    private final PasswordEncoder encoder;


    public AddCosaUseCase(CosaRepository cosaRepository, CosaMapper cosaMapper, PasswordEncoder encoder) {
        this.cosaRepository = cosaRepository;
        this.cosaMapper = cosaMapper;
        this.encoder = encoder;
    }

    public Cosa newCosa(Cosa cosa) {
        CosaEntity entity = cosaMapper.toEntity(cosa);
        entity.setNombreHash(encoder.encode(cosa.nombre()));

        return cosaMapper.toModel(cosaRepository.save(entity));
    }

}
