package com.ventaperritos.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class VacunaAsignacionRequest {

    @NotNull(message = "El ID de la vacuna es obligatorio")
    private Long vacunaId;
    private LocalDate fechaAplicacion;
    private String dosis;
    private String observaciones;

    public Long getVacunaId() { return vacunaId; }
    public void setVacunaId(Long vacunaId) { this.vacunaId = vacunaId; }

    public LocalDate getFechaAplicacion() { return fechaAplicacion; }
    public void setFechaAplicacion(LocalDate fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
