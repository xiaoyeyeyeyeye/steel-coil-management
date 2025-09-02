package org.example.repository;

import org.example.entity.SteelCoil;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SteelCoilRepository extends JpaRepository<SteelCoil, Long> {
    Optional<SteelCoil> findByCoilNo(String coilNo);
    boolean existsByCoilNo(String coilNo);
}
