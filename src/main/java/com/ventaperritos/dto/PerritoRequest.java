package com.ventaperritos.dto;

import com.ventaperritos.model.Perrito;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PerritoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String nombre;
    private Long razaId;

    @NotNull(message = "La edad en semanas es obligatoria")
    @Min(value = 1, message = "La edad mínima es 1 semana")
    private Integer edadSemanas;

    @NotNull(message = "El género es obligatorio")
    private Perrito.Genero genero;

    private String color;
    private BigDecimal pesoKg;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    private BigDecimal precio;

    private String moneda;
    private Boolean disponible;
    private String descripcion;
    private String imagenUrl;
    private Boolean tienePedigri;
    private String numeroPedigri;
    private Boolean estaVacunado;
    private Boolean desparasitado;
    private Boolean microchip;
    private String numeroMicrochip;
    private String notasSalud;
    private LocalDate fechaNacimiento;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getRazaId() { return razaId; }
    public void setRazaId(Long razaId) { this.razaId = razaId; }

    public Integer getEdadSemanas() { return edadSemanas; }
    public void setEdadSemanas(Integer edadSemanas) { this.edadSemanas = edadSemanas; }

    public Perrito.Genero getGenero() { return genero; }
    public void setGenero(Perrito.Genero genero) { this.genero = genero; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public BigDecimal getPesoKg() { return pesoKg; }
    public void setPesoKg(BigDecimal pesoKg) { this.pesoKg = pesoKg; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }

    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public Boolean getTienePedigri() { return tienePedigri; }
    public void setTienePedigri(Boolean tienePedigri) { this.tienePedigri = tienePedigri; }

    public String getNumeroPedigri() { return numeroPedigri; }
    public void setNumeroPedigri(String numeroPedigri) { this.numeroPedigri = numeroPedigri; }

    public Boolean getEstaVacunado() { return estaVacunado; }
    public void setEstaVacunado(Boolean estaVacunado) { this.estaVacunado = estaVacunado; }

    public Boolean getDesparasitado() { return desparasitado; }
    public void setDesparasitado(Boolean desparasitado) { this.desparasitado = desparasitado; }

    public Boolean getMicrochip() { return microchip; }
    public void setMicrochip(Boolean microchip) { this.microchip = microchip; }

    public String getNumeroMicrochip() { return numeroMicrochip; }
    public void setNumeroMicrochip(String numeroMicrochip) { this.numeroMicrochip = numeroMicrochip; }

    public String getNotasSalud() { return notasSalud; }
    public void setNotasSalud(String notasSalud) { this.notasSalud = notasSalud; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}
