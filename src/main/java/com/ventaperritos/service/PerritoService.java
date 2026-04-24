package com.ventaperritos.service;

import com.ventaperritos.dto.EstadisticasResponse;
import com.ventaperritos.dto.PerritoRequest;
import com.ventaperritos.dto.VacunaAsignacionRequest;
import com.ventaperritos.exception.BadRequestException;
import com.ventaperritos.exception.ResourceNotFoundException;
import com.ventaperritos.model.Perrito;
import com.ventaperritos.model.PerritoVacuna;
import com.ventaperritos.model.Raza;
import com.ventaperritos.model.Vacuna;
import com.ventaperritos.repository.PerritoRepository;
import com.ventaperritos.repository.PerritoVacunaRepository;
import com.ventaperritos.repository.RazaRepository;
import com.ventaperritos.repository.VacunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PerritoService {

    private final PerritoRepository       perritoRepo;
    private final RazaRepository          razaRepo;
    private final VacunaRepository        vacunaRepo;
    private final PerritoVacunaRepository pvRepo;

    public PerritoService(PerritoRepository perritoRepo, RazaRepository razaRepo,
                          VacunaRepository vacunaRepo, PerritoVacunaRepository pvRepo) {
        this.perritoRepo = perritoRepo;
        this.razaRepo    = razaRepo;
        this.vacunaRepo  = vacunaRepo;
        this.pvRepo      = pvRepo;
    }

    public List<Perrito> listarConFiltros(Long razaId, Boolean disponible, String generoStr,
            Boolean vacunado, Boolean pedigri, BigDecimal precioMin, BigDecimal precioMax) {
        Perrito.Genero genero = null;
        if (generoStr != null && !generoStr.isBlank()) {
            try { genero = Perrito.Genero.valueOf(generoStr.toUpperCase()); }
            catch (IllegalArgumentException e) { throw new BadRequestException("Género inválido. Use MACHO o HEMBRA"); }
        }
        return perritoRepo.buscarConFiltros(razaId, disponible, genero, vacunado, pedigri, precioMin, precioMax);
    }

    public Perrito buscarPorId(Long id) {
        return perritoRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Perrito", id));
    }

    @Transactional
    public Perrito crear(PerritoRequest req) {
        Raza raza = resolverRaza(req.getRazaId());
        Perrito perrito = Perrito.builder()
                .nombre(req.getNombre().trim())
                .raza(raza)
                .edadSemanas(req.getEdadSemanas())
                .genero(req.getGenero())
                .color(req.getColor())
                .pesoKg(req.getPesoKg())
                .precio(req.getPrecio())
                .moneda(req.getMoneda() != null ? req.getMoneda() : "HNL")
                .disponible(req.getDisponible() != null ? req.getDisponible() : true)
                .descripcion(req.getDescripcion())
                .imagenUrl(req.getImagenUrl())
                .tienePedigri(req.getTienePedigri() != null ? req.getTienePedigri() : false)
                .numeroPedigri(req.getNumeroPedigri())
                .estaVacunado(req.getEstaVacunado() != null ? req.getEstaVacunado() : false)
                .desparasitado(req.getDesparasitado() != null ? req.getDesparasitado() : false)
                .microchip(req.getMicrochip() != null ? req.getMicrochip() : false)
                .numeroMicrochip(req.getNumeroMicrochip())
                .notasSalud(req.getNotasSalud())
                .fechaNacimiento(req.getFechaNacimiento())
                .build();
        return perritoRepo.save(perrito);
    }

    @Transactional
    public Perrito actualizar(Long id, PerritoRequest req) {
        Perrito p = buscarPorId(id);
        if (req.getNombre()         != null) p.setNombre(req.getNombre().trim());
        if (req.getRazaId()         != null) p.setRaza(resolverRaza(req.getRazaId()));
        if (req.getEdadSemanas()    != null) p.setEdadSemanas(req.getEdadSemanas());
        if (req.getGenero()         != null) p.setGenero(req.getGenero());
        if (req.getColor()          != null) p.setColor(req.getColor());
        if (req.getPesoKg()         != null) p.setPesoKg(req.getPesoKg());
        if (req.getPrecio()         != null) p.setPrecio(req.getPrecio());
        if (req.getMoneda()         != null) p.setMoneda(req.getMoneda());
        if (req.getDisponible()     != null) p.setDisponible(req.getDisponible());
        if (req.getDescripcion()    != null) p.setDescripcion(req.getDescripcion());
        if (req.getImagenUrl()      != null) p.setImagenUrl(req.getImagenUrl());
        if (req.getTienePedigri()   != null) p.setTienePedigri(req.getTienePedigri());
        if (req.getNumeroPedigri()  != null) p.setNumeroPedigri(req.getNumeroPedigri());
        if (req.getEstaVacunado()   != null) p.setEstaVacunado(req.getEstaVacunado());
        if (req.getDesparasitado()  != null) p.setDesparasitado(req.getDesparasitado());
        if (req.getMicrochip()      != null) p.setMicrochip(req.getMicrochip());
        if (req.getNumeroMicrochip()!= null) p.setNumeroMicrochip(req.getNumeroMicrochip());
        if (req.getNotasSalud()     != null) p.setNotasSalud(req.getNotasSalud());
        if (req.getFechaNacimiento()!= null) p.setFechaNacimiento(req.getFechaNacimiento());
        return perritoRepo.save(p);
    }

    @Transactional
    public String eliminar(Long id) {
        Perrito p = buscarPorId(id);
        String nombre = p.getNombre();
        perritoRepo.delete(p);
        return "Perrito '" + nombre + "' eliminado correctamente";
    }

    public List<PerritoVacuna> listarVacunas(Long perritoId) {
        buscarPorId(perritoId);
        return pvRepo.findByPerritoId(perritoId);
    }

    @Transactional
    public PerritoVacuna asignarVacuna(Long perritoId, VacunaAsignacionRequest req) {
        Perrito perrito = buscarPorId(perritoId);
        Vacuna vacuna = vacunaRepo.findById(req.getVacunaId())
                .orElseThrow(() -> new ResourceNotFoundException("Vacuna", req.getVacunaId()));
        if (pvRepo.existsByPerritoIdAndVacunaId(perritoId, req.getVacunaId()))
            throw new BadRequestException("El perrito ya tiene registrada la vacuna: " + vacuna.getNombre());
        PerritoVacuna pv = PerritoVacuna.builder()
                .perrito(perrito).vacuna(vacuna)
                .fechaAplicacion(req.getFechaAplicacion())
                .dosis(req.getDosis())
                .observaciones(req.getObservaciones())
                .build();
        PerritoVacuna saved = pvRepo.save(pv);
        if (!perrito.getEstaVacunado()) { perrito.setEstaVacunado(true); perritoRepo.save(perrito); }
        return saved;
    }

    @Transactional
    public void removerVacuna(Long perritoId, Long vacunaId) {
        buscarPorId(perritoId);
        PerritoVacuna pv = pvRepo.findByPerritoIdAndVacunaId(perritoId, vacunaId)
                .orElseThrow(() -> new ResourceNotFoundException("Vacuna " + vacunaId + " no encontrada en el perrito " + perritoId));
        pvRepo.delete(pv);
    }

    public EstadisticasResponse obtenerEstadisticas() {
        List<Map<String, Object>> porRaza = perritoRepo.countByRaza().stream().map(row -> {
            Map<String, Object> m = new HashMap<>();
            m.put("raza",  row[0] != null ? row[0].toString() : "Sin raza");
            m.put("total", row[1]);
            return m;
        }).toList();
        List<Map<String, Object>> porGenero = perritoRepo.countByGenero().stream().map(row -> {
            Map<String, Object> m = new HashMap<>();
            m.put("genero", row[0]);
            m.put("total",  row[1]);
            return m;
        }).toList();
        return EstadisticasResponse.builder()
                .totalPerritos(perritoRepo.count())
                .disponibles(perritoRepo.countByDisponibleTrue())
                .vendidos(perritoRepo.countByDisponibleFalse())
                .conPedigri(perritoRepo.countByTienePedigriTrue())
                .vacunados(perritoRepo.countByEstaVacunadoTrue())
                .precioPromedio(perritoRepo.findPrecioPromedio())
                .porRaza(porRaza).porGenero(porGenero)
                .build();
    }

    private Raza resolverRaza(Long razaId) {
        if (razaId == null) return null;
        return razaRepo.findById(razaId).orElseThrow(() -> new ResourceNotFoundException("Raza", razaId));
    }
}
