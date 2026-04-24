package com.ventaperritos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "razas")
public class Raza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la raza es obligatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Tamano tamano = Tamano.MEDIANO;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "raza", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Perrito> perritos;

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    public Raza() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre;
        private String descripcion;
        private Tamano tamano = Tamano.MEDIANO;

        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder descripcion(String descripcion) { this.descripcion = descripcion; return this; }
        public Builder tamano(Tamano tamano) { this.tamano = tamano; return this; }

        public Raza build() {
            Raza r = new Raza();
            r.nombre = this.nombre;
            r.descripcion = this.descripcion;
            r.tamano = this.tamano;
            return r;
        }
    }

    public enum Tamano { PEQUENO, MEDIANO, GRANDE }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Tamano getTamano() { return tamano; }
    public void setTamano(Tamano tamano) { this.tamano = tamano; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Perrito> getPerritos() { return perritos; }
}
