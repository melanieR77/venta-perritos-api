package com.ventaperritos.repository;

import com.ventaperritos.model.PerritoVacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PerritoVacunaRepository extends JpaRepository<PerritoVacuna, Long> {
    List<PerritoVacuna> findByPerritoId(Long perritoId);
    Optional<PerritoVacuna> findByPerritoIdAndVacunaId(Long perritoId, Long vacunaId);
    boolean existsByPerritoIdAndVacunaId(Long perritoId, Long vacunaId);
}
