package com.ventaperritos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "perritos")
public class Perrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del perrito es obligatorio")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nombre;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "raza_id")
    private Raza raza;

    @NotNull(message = "La edad en semanas es obligatoria")
    @Min(value = 1, message = "La edad debe ser al menos 1 semana")
    @Column(name = "edad_semanas", nullable = false)
    private Integer edadSemanas;

    @NotNull(message = "El género es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Genero genero;

    @Column(length = 80)
    private String color;

    @Column(name = "peso_kg", precision = 5, scale = 2)
    private BigDecimal pesoKg;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(length = 10)
    private String moneda = "HNL";

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(length = 1000)
    private String descripcion;

    @Column(name = "imagen_url", length = 500)
    private String imagenUrl;

    @Column(name = "tiene_pedigri", nullable = false)
    private Boolean tienePedigri = false;

    @Column(name = "numero_pedigri", length = 100)
    private String numeroPedigri;

    @Column(name = "esta_vacunado", nullable = false)
    private Boolean estaVacunado = false;

    @Column(nullable = false)
    private Boolean desparasitado = false;

    @Column(nullable = false)
    private Boolean microchip = false;

    @Column(name = "numero_microchip", length = 100)
    private String numeroMicrochip;

    @Column(name = "notas_salud", length = 1000)
    private String notasSalud;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "perrito", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PerritoVacuna> vacunasAplicadas = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Perrito() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nombre;
        private Raza raza;
        private Integer edadSemanas;
        private Genero genero;
        private String color;
        private BigDecimal pesoKg;
        private LocalDate fechaNacimiento;
        private BigDecimal precio;
        private String moneda = "HNL";
        private Boolean disponible = true;
        private String descripcion;
        private String imagenUrl;
        private Boolean tienePedigri = false;
        private String numeroPedigri;
        private Boolean estaVacunado = false;
        private Boolean desparasitado = false;
        private Boolean microchip = false;
        private String numeroMicrochip;
        private String notasSalud;

        public Builder nombre(String v) { this.nombre = v; return this; }
        public Builder raza(Raza v) { this.raza = v; return this; }
        public Builder edadSemanas(Integer v) { this.edadSemanas = v; return this; }
        public Builder genero(Genero v) { this.genero = v; return this; }
        public Builder color(String v) { this.color = v; return this; }
        public Builder pesoKg(BigDecimal v) { this.pesoKg = v; return this; }
        public Builder fechaNacimiento(LocalDate v) { this.fechaNacimiento = v; return this; }
        public Builder precio(BigDecimal v) { this.precio = v; return this; }
        public Builder moneda(String v) { this.moneda = v; return this; }
        public Builder disponible(Boolean v) { this.disponible = v; return this; }
        public Builder descripcion(String v) { this.descripcion = v; return this; }
        public Builder imagenUrl(String v) { this.imagenUrl = v; return this; }
        public Builder tienePedigri(Boolean v) { this.tienePedigri = v; return this; }
        public Builder numeroPedigri(String v) { this.numeroPedigri = v; return this; }
        public Builder estaVacunado(Boolean v) { this.estaVacunado = v; return this; }
        public Builder desparasitado(Boolean v) { this.desparasitado = v; return this; }
        public Builder microchip(Boolean v) { this.microchip = v; return this; }
        public Builder numeroMicrochip(String v) { this.numeroMicrochip = v; return this; }
        public Builder notasSalud(String v) { this.notasSalud = v; return this; }

        public Perrito build() {
            Perrito p = new Perrito();
            p.nombre = nombre; p.raza = raza; p.edadSemanas = edadSemanas;
            p.genero = genero; p.color = color; p.pesoKg = pesoKg;
            p.fechaNacimiento = fechaNacimiento; p.precio = precio;
            p.moneda = moneda; p.disponible = disponible; p.descripcion = descripcion;
            p.imagenUrl = imagenUrl; p.tienePedigri = tienePedigri;
            p.numeroPedigri = numeroPedigri; p.estaVacunado = estaVacunado;
            p.desparasitado = desparasitado; p.microchip = microchip;
            p.numeroMicrochip = numeroMicrochip; p.notasSalud = notasSalud;
            return p;
        }
    }

    public enum Genero { MACHO, HEMBRA }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { nombre = v; }
    public Raza getRaza() { return raza; }
    public void setRaza(Raza v) { raza = v; }
    public Integer getEdadSemanas() { return edadSemanas; }
    public void setEdadSemanas(Integer v) { edadSemanas = v; }
    public Genero getGenero() { return genero; }
    public void setGenero(Genero v) { genero = v; }
    public String getColor() { return color; }
    public void setColor(String v) { color = v; }
    public BigDecimal getPesoKg() { return pesoKg; }
    public void setPesoKg(BigDecimal v) { pesoKg = v; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate v) { fechaNacimiento = v; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal v) { precio = v; }
    public String getMoneda() { return moneda; }
    public void setMoneda(String v) { moneda = v; }
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean v) { disponible = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { descripcion = v; }
    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String v) { imagenUrl = v; }
    public Boolean getTienePedigri() { return tienePedigri; }
    public void setTienePedigri(Boolean v) { tienePedigri = v; }
    public String getNumeroPedigri() { return numeroPedigri; }
    public void setNumeroPedigri(String v) { numeroPedigri = v; }
    public Boolean getEstaVacunado() { return estaVacunado; }
    public void setEstaVacunado(Boolean v) { estaVacunado = v; }
    public Boolean getDesparasitado() { return desparasitado; }
    public void setDesparasitado(Boolean v) { desparasitado = v; }
    public Boolean getMicrochip() { return microchip; }
    public void setMicrochip(Boolean v) { microchip = v; }
    public String getNumeroMicrochip() { return numeroMicrochip; }
    public void setNumeroMicrochip(String v) { numeroMicrochip = v; }
    public String getNotasSalud() { return notasSalud; }
    public void setNotasSalud(String v) { notasSalud = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<PerritoVacuna> getVacunasAplicadas() { return vacunasAplicadas; }
    public void setVacunasAplicadas(List<PerritoVacuna> v) { vacunasAplicadas = v; }
}
