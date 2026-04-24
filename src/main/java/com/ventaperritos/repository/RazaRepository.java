package com.ventaperritos.repository;

import com.ventaperritos.model.Raza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RazaRepository extends JpaRepository<Raza, Long> {
    Optional<Raza> findByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCase(String nombre);
}
