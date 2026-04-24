package com.ventaperritos.service;

import com.ventaperritos.exception.BadRequestException;
import com.ventaperritos.exception.ResourceNotFoundException;
import com.ventaperritos.model.Vacuna;
import com.ventaperritos.repository.VacunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class VacunaService {

    private final VacunaRepository vacunaRepository;

    public VacunaService(VacunaRepository vacunaRepository) {
        this.vacunaRepository = vacunaRepository;
    }

    public List<Vacuna> listarTodas() { return vacunaRepository.findAll(); }

    public Vacuna buscarPorId(Long id) {
        return vacunaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacuna", id));
    }

    @Transactional
    public Vacuna crear(Vacuna vacuna) {
        if (vacunaRepository.existsByNombreIgnoreCase(vacuna.getNombre()))
            throw new BadRequestException("La vacuna '" + vacuna.getNombre() + "' ya existe");
        return vacunaRepository.save(vacuna);
    }

    @Transactional
    public void eliminar(Long id) {
        vacunaRepository.delete(buscarPorId(id));
    }
}
