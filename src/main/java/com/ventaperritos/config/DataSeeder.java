package com.ventaperritos.config;

import com.ventaperritos.model.*;
import com.ventaperritos.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final RazaRepository razaRepo;
    private final VacunaRepository vacunaRepo;
    private final PerritoRepository perritoRepo;
    private final PerritoVacunaRepository pvRepo;

    public DataSeeder(RazaRepository razaRepo, VacunaRepository vacunaRepo,
                      PerritoRepository perritoRepo, PerritoVacunaRepository pvRepo) {
        this.razaRepo = razaRepo;
        this.vacunaRepo = vacunaRepo;
        this.perritoRepo = perritoRepo;
        this.pvRepo = pvRepo;
    }

    @Override
    public void run(String... args) {
        if (razaRepo.count() == 0) {
            List<Raza> razas = List.of(
                Raza.builder().nombre("Golden Retriever").descripcion("Dulce, inteligente y leal.").tamano(Raza.Tamano.GRANDE).build(),
                Raza.builder().nombre("French Bulldog").descripcion("Compacto, juguetón y lleno de personalidad.").tamano(Raza.Tamano.PEQUENO).build(),
                Raza.builder().nombre("Labrador Retriever").descripcion("El compañero ideal para toda la familia.").tamano(Raza.Tamano.GRANDE).build(),
                Raza.builder().nombre("Pomeranian").descripcion("Pequeño con gran personalidad.").tamano(Raza.Tamano.PEQUENO).build(),
                Raza.builder().nombre("Beagle").descripcion("Curioso, amigable y excelente olfato.").tamano(Raza.Tamano.MEDIANO).build(),
                Raza.builder().nombre("Shih Tzu").descripcion("Cariñoso y adaptable para apartamento.").tamano(Raza.Tamano.PEQUENO).build()
            );
            razaRepo.saveAll(razas);
            log.info("✅ {} razas insertadas", razas.size());
        }

        if (vacunaRepo.count() == 0) {
            List<Vacuna> vacunas = List.of(
                Vacuna.builder().nombre("Moquillo").descripcion("Protege contra el distemper canino").build(),
                Vacuna.builder().nombre("Parvovirus").descripcion("Protege contra parvovirus canino").build(),
                Vacuna.builder().nombre("Hepatitis").descripcion("Protege contra hepatitis infecciosa canina").build(),
                Vacuna.builder().nombre("Parainfluenza").descripcion("Protege contra parainfluenza canina").build(),
                Vacuna.builder().nombre("Leptospirosis").descripcion("Protege contra leptospirosis").build(),
                Vacuna.builder().nombre("Rabia").descripcion("Vacuna antirrábica obligatoria").build(),
                Vacuna.builder().nombre("Bordetella").descripcion("Protege contra tos de las perreras").build(),
                Vacuna.builder().nombre("Coronavirus Canino").descripcion("Protege contra gastroenteritis").build()
            );
            vacunaRepo.saveAll(vacunas);
            log.info("✅ {} vacunas insertadas", vacunas.size());
        }

        if (perritoRepo.count() == 0) {
            Raza golden   = razaRepo.findByNombreIgnoreCase("Golden Retriever").orElseThrow();
            Raza bulldog  = razaRepo.findByNombreIgnoreCase("French Bulldog").orElseThrow();
            Raza labrador = razaRepo.findByNombreIgnoreCase("Labrador Retriever").orElseThrow();
            Raza pomerian = razaRepo.findByNombreIgnoreCase("Pomeranian").orElseThrow();
            Raza beagle   = razaRepo.findByNombreIgnoreCase("Beagle").orElseThrow();
            Raza shihTzu  = razaRepo.findByNombreIgnoreCase("Shih Tzu").orElseThrow();

            List<Perrito> perritos = List.of(
                Perrito.builder().nombre("Max").raza(golden).edadSemanas(8).genero(Perrito.Genero.MACHO)
                    .color("Dorado").pesoKg(new BigDecimal("3.2")).precio(new BigDecimal("8500"))
                    .tienePedigri(true).numeroPedigri("PED-001").estaVacunado(true).desparasitado(true)
                    .descripcion("Cachorro muy activo y cariñoso.").imagenUrl("/golden-retriever.jpg")
                    .fechaNacimiento(LocalDate.of(2024, 2, 15)).disponible(true).build(),
                Perrito.builder().nombre("Luna").raza(bulldog).edadSemanas(10).genero(Perrito.Genero.HEMBRA)
                    .color("Blanco y Negro").pesoKg(new BigDecimal("2.1")).precio(new BigDecimal("12000"))
                    .tienePedigri(true).numeroPedigri("PED-002").estaVacunado(true).desparasitado(true).microchip(true)
                    .descripcion("Temperamento tranquilo, ideal para apartamento.").imagenUrl("/french-bulldog.jpg")
                    .fechaNacimiento(LocalDate.of(2024, 1, 20)).disponible(true).build(),
                Perrito.builder().nombre("Rocky").raza(labrador).edadSemanas(9).genero(Perrito.Genero.MACHO)
                    .color("Amarillo").pesoKg(new BigDecimal("4.0")).precio(new BigDecimal("7500"))
                    .estaVacunado(true).desparasitado(true)
                    .descripcion("Energético y muy obediente.").imagenUrl("/labrador-retriever.jpg")
                    .fechaNacimiento(LocalDate.of(2024, 2, 5)).disponible(true).build(),
                Perrito.builder().nombre("Nala").raza(pomerian).edadSemanas(12).genero(Perrito.Genero.HEMBRA)
                    .color("Naranja").pesoKg(new BigDecimal("1.5")).precio(new BigDecimal("10000"))
                    .tienePedigri(true).numeroPedigri("PED-003").estaVacunado(true).desparasitado(true).microchip(true)
                    .descripcion("Elegante y llena de energía.").imagenUrl("/pomeranian.jpg")
                    .fechaNacimiento(LocalDate.of(2023, 12, 28)).disponible(true).build(),
                Perrito.builder().nombre("Bruno").raza(beagle).edadSemanas(8).genero(Perrito.Genero.MACHO)
                    .color("Tricolor").pesoKg(new BigDecimal("2.8")).precio(new BigDecimal("6500"))
                    .estaVacunado(true)
                    .descripcion("Muy curioso, le encanta explorar.").imagenUrl("/beagle.jpg")
                    .fechaNacimiento(LocalDate.of(2024, 2, 20)).disponible(true).build(),
                Perrito.builder().nombre("Coco").raza(shihTzu).edadSemanas(14).genero(Perrito.Genero.HEMBRA)
                    .color("Blanco y Café").pesoKg(new BigDecimal("2.0")).precio(new BigDecimal("9000"))
                    .tienePedigri(true).numeroPedigri("PED-004").estaVacunado(true).desparasitado(true)
                    .descripcion("Muy cariñosa, perfecta para niños.").imagenUrl("/shih-tzu.jpg")
                    .fechaNacimiento(LocalDate.of(2023, 12, 10)).disponible(true).build()
            );
            perritoRepo.saveAll(perritos);
            log.info("✅ {} perritos de ejemplo insertados", perritos.size());

            Perrito max = perritos.get(0);
            List<String> vacunasMax = List.of("Moquillo","Parvovirus","Hepatitis","Rabia");
            vacunasMax.forEach(nombre -> vacunaRepo.findByNombreIgnoreCase(nombre).ifPresent(v ->
                pvRepo.save(PerritoVacuna.builder()
                    .perrito(max).vacuna(v)
                    .fechaAplicacion(LocalDate.of(2024, 3, 1))
                    .dosis("1ra dosis").build())
            ));
            log.info("✅ Vacunas asignadas a Max");
        }
    }
}
