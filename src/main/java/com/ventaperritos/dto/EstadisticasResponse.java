package com.ventaperritos.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class EstadisticasResponse {

    private long totalPerritos;
    private long disponibles;
    private long vendidos;
    private long conPedigri;
    private long vacunados;
    private BigDecimal precioPromedio;
    private List<Map<String, Object>> porRaza;
    private List<Map<String, Object>> porGenero;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private long totalPerritos, disponibles, vendidos, conPedigri, vacunados;
        private BigDecimal precioPromedio;
        private List<Map<String, Object>> porRaza, porGenero;

        public Builder totalPerritos(long v) { totalPerritos = v; return this; }
        public Builder disponibles(long v) { disponibles = v; return this; }
        public Builder vendidos(long v) { vendidos = v; return this; }
        public Builder conPedigri(long v) { conPedigri = v; return this; }
        public Builder vacunados(long v) { vacunados = v; return this; }
        public Builder precioPromedio(BigDecimal v) { precioPromedio = v; return this; }
        public Builder porRaza(List<Map<String, Object>> v) { porRaza = v; return this; }
        public Builder porGenero(List<Map<String, Object>> v) { porGenero = v; return this; }

        public EstadisticasResponse build() {
            EstadisticasResponse e = new EstadisticasResponse();
            e.totalPerritos = totalPerritos; e.disponibles = disponibles;
            e.vendidos = vendidos; e.conPedigri = conPedigri;
            e.vacunados = vacunados; e.precioPromedio = precioPromedio;
            e.porRaza = porRaza; e.porGenero = porGenero;
            return e;
        }
    }

    public long getTotalPerritos() { return totalPerritos; }
    public long getDisponibles() { return disponibles; }
    public long getVendidos() { return vendidos; }
    public long getConPedigri() { return conPedigri; }
    public long getVacunados() { return vacunados; }
    public BigDecimal getPrecioPromedio() { return precioPromedio; }
    public List<Map<String, Object>> getPorRaza() { return porRaza; }
    public List<Map<String, Object>> getPorGenero() { return porGenero; }
}
