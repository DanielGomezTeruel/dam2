package org.example.springito.data;

import org.example.springito.data.modelo.CosaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface CosaRepository  extends JpaRepository<CosaEntity, Long> {

    Optional<CosaEntity> findByNombre(String name);

    boolean existsByNombre(String name);

}
