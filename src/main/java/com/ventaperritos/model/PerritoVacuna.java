package com.ventaperritos.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "perrito_vacunas")
public class PerritoVacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "perrito_id", nullable = false)
    private Perrito perrito;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vacuna_id", nullable = false)
    private Vacuna vacuna;

    @Column(name = "fecha_aplicacion")
    private LocalDate fechaAplicacion;

    @Column(length = 50)
    private String dosis;

    @Column(length = 200)
    private String observaciones;

    public PerritoVacuna() {}

    // Builder pattern manual
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Perrito perrito;
        private Vacuna vacuna;
        private LocalDate fechaAplicacion;
        private String dosis;
        private String observaciones;

        public Builder perrito(Perrito perrito) { this.perrito = perrito; return this; }
        public Builder vacuna(Vacuna vacuna) { this.vacuna = vacuna; return this; }
        public Builder fechaAplicacion(LocalDate fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; return this; }
        public Builder dosis(String dosis) { this.dosis = dosis; return this; }
        public Builder observaciones(String observaciones) { this.observaciones = observaciones; return this; }

        public PerritoVacuna build() {
            PerritoVacuna pv = new PerritoVacuna();
            pv.perrito = this.perrito;
            pv.vacuna = this.vacuna;
            pv.fechaAplicacion = this.fechaAplicacion;
            pv.dosis = this.dosis;
            pv.observaciones = this.observaciones;
            return pv;
        }
    }

    public Long getId() { return id; }
    public Perrito getPerrito() { return perrito; }
    public void setPerrito(Perrito perrito) { this.perrito = perrito; }
    public Vacuna getVacuna() { return vacuna; }
    public void setVacuna(Vacuna vacuna) { this.vacuna = vacuna; }
    public LocalDate getFechaAplicacion() { return fechaAplicacion; }
    public void setFechaAplicacion(LocalDate fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; }
    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
