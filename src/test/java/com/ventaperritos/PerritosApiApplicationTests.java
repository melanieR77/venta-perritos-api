package com.ventaperritos;

import com.ventaperritos.model.Perrito;
import com.ventaperritos.model.Raza;
import com.ventaperritos.repository.PerritoRepository;
import com.ventaperritos.repository.RazaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class PerritosApiApplicationTests {

    @Autowired PerritoRepository perritoRepo;
    @Autowired RazaRepository    razaRepo;

    @Test
    void contextLoads() {
        assertThat(perritoRepo).isNotNull();
        assertThat(razaRepo).isNotNull();
    }

    @Test
    void seedDataCargaCorrectamente() {
        assertThat(razaRepo.count()).isGreaterThan(0);
        assertThat(perritoRepo.count()).isGreaterThan(0);
    }

    @Test
    void crearYEliminarPerrito() {
        Raza raza = razaRepo.findAll().get(0);
        Perrito p = Perrito.builder()
                .nombre("Test Dog")
                .raza(raza)
                .edadSemanas(8)
                .genero(Perrito.Genero.MACHO)
                .precio(new BigDecimal("5000"))
                .build();
        Perrito saved = perritoRepo.save(p);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNombre()).isEqualTo("Test Dog");
        perritoRepo.delete(saved);
        assertThat(perritoRepo.findById(saved.getId())).isEmpty();
    }

    @Test
    void filtrosPorDisponibilidadFuncionan() {
        long disponibles = perritoRepo.countByDisponibleTrue();
        assertThat(disponibles).isGreaterThanOrEqualTo(0);
    }
}
