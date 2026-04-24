package com.ventaperritos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "vacunas")
public class Vacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la vacuna es obligatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @OneToMany(mappedBy = "vacuna", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<PerritoVacuna> perritoVacunas;

    public Vacuna() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre;
        private String descripcion;

        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder descripcion(String descripcion) { this.descripcion = descripcion; return this; }

        public Vacuna build() {
            Vacuna v = new Vacuna();
            v.nombre = this.nombre;
            v.descripcion = this.descripcion;
            return v;
        }
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<PerritoVacuna> getPerritoVacunas() { return perritoVacunas; }
}
