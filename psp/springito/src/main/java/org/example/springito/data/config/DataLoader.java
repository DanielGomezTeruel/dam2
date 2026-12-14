package org.example.springito.data.config;



import org.example.springito.data.CosaRepository;
import org.example.springito.data.modelo.CosaEntity;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
//@Profile("dev")
public class DataLoader {

    @Bean
    ApplicationRunner cargarCosas(CosaRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {


                repo.save(CosaEntity.builder()
                        .nombre("cosa1")
                        .nombreHash(encoder.encode("cosa1"))
                        .build());

                repo.save(CosaEntity.builder()
                        .nombre("cosa2")
                        .nombreHash(encoder.encode("cosa2"))
                        .build());

                repo.save(CosaEntity.builder()
                        .nombre("cosa3")
                        .nombreHash(encoder.encode("cosa3"))
                        .build());
            }
        };
    }
}
