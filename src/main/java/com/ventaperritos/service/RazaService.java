package com.ventaperritos.service;

import com.ventaperritos.exception.BadRequestException;
import com.ventaperritos.exception.ResourceNotFoundException;
import com.ventaperritos.model.Raza;
import com.ventaperritos.repository.RazaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RazaService {

    private final RazaRepository razaRepository;

    public RazaService(RazaRepository razaRepository) {
        this.razaRepository = razaRepository;
    }

    public List<Raza> listarTodas() { return razaRepository.findAll(); }

    public Raza buscarPorId(Long id) {
        return razaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Raza", id));
    }

    @Transactional
    public Raza crear(Raza raza) {
        if (razaRepository.existsByNombreIgnoreCase(raza.getNombre()))
            throw new BadRequestException("La raza '" + raza.getNombre() + "' ya existe");
        return razaRepository.save(raza);
    }

    @Transactional
    public Raza actualizar(Long id, Raza datos) {
        Raza raza = buscarPorId(id);
        if (!raza.getNombre().equalsIgnoreCase(datos.getNombre())
                && razaRepository.existsByNombreIgnoreCase(datos.getNombre()))
            throw new BadRequestException("Ya existe una raza con ese nombre");
        raza.setNombre(datos.getNombre());
        raza.setDescripcion(datos.getDescripcion());
        raza.setTamano(datos.getTamano());
        return razaRepository.save(raza);
    }

    @Transactional
    public void eliminar(Long id) {
        razaRepository.delete(buscarPorId(id));
    }
}
