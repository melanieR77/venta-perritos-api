package com.ventaperritos.repository;

import com.ventaperritos.model.Perrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PerritoRepository extends JpaRepository<Perrito, Long> {

    @Query("""
        SELECT p FROM Perrito p LEFT JOIN p.raza r
        WHERE (:razaId    IS NULL OR r.id            = :razaId)
          AND (:disponible IS NULL OR p.disponible   = :disponible)
          AND (:genero     IS NULL OR p.genero        = :genero)
          AND (:vacunado   IS NULL OR p.estaVacunado  = :vacunado)
          AND (:pedigri    IS NULL OR p.tienePedigri  = :pedigri)
          AND (:precioMin  IS NULL OR p.precio       >= :precioMin)
          AND (:precioMax  IS NULL OR p.precio       <= :precioMax)
        ORDER BY p.createdAt DESC
    """)
    List<Perrito> buscarConFiltros(
            @Param("razaId")     Long razaId,
            @Param("disponible") Boolean disponible,
            @Param("genero")     Perrito.Genero genero,
            @Param("vacunado")   Boolean vacunado,
            @Param("pedigri")    Boolean pedigri,
            @Param("precioMin")  BigDecimal precioMin,
            @Param("precioMax")  BigDecimal precioMax
    );

    long countByDisponibleTrue();
    long countByDisponibleFalse();
    long countByTienePedigriTrue();
    long countByEstaVacunadoTrue();

    @Query("SELECT AVG(p.precio) FROM Perrito p")
    BigDecimal findPrecioPromedio();

    @Query("SELECT r.nombre, COUNT(p) FROM Perrito p LEFT JOIN p.raza r GROUP BY r.nombre ORDER BY COUNT(p) DESC")
    List<Object[]> countByRaza();

    @Query("SELECT p.genero, COUNT(p) FROM Perrito p GROUP BY p.genero")
    List<Object[]> countByGenero();
}
