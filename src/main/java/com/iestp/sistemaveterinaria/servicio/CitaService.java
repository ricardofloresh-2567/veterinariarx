package com.iestp.sistemaveterinaria.servicio;

import com.iestp.sistemaveterinaria.config.LoggerSistema;
import com.iestp.sistemaveterinaria.dao.CitaRepository;
import com.iestp.sistemaveterinaria.dao.MascotaRepository;
import com.iestp.sistemaveterinaria.dao.VeterinarioRepository;
import com.iestp.sistemaveterinaria.excepciones.CitaNoEncontradaException;
import com.iestp.sistemaveterinaria.excepciones.MascotaNoEncontradaException;
import com.iestp.sistemaveterinaria.excepciones.VeterinarioNoEncontradoException;
import com.iestp.sistemaveterinaria.modelo.Cita;
import com.iestp.sistemaveterinaria.modelo.EstadoCita;
import com.iestp.sistemaveterinaria.modelo.Mascota;
import com.iestp.sistemaveterinaria.modelo.Veterinario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final MascotaRepository mascotaRepository;
    private final VeterinarioRepository veterinarioRepository;
    private final LoggerSistema logger;

    public CitaService(CitaRepository citaRepository,
                       MascotaRepository mascotaRepository,
                       VeterinarioRepository veterinarioRepository,
                       LoggerSistema logger) {
        this.citaRepository = citaRepository;
        this.mascotaRepository = mascotaRepository;
        this.veterinarioRepository = veterinarioRepository;
        this.logger = logger;
    }

    public List<Cita> listar() {
        return citaRepository.findAllByOrderByFechaAsc();
    }

    public Cita obtenerPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new CitaNoEncontradaException(id));
    }

    @Transactional
    public Cita crear(Cita cita) {
        if (cita.getMascota() == null || cita.getMascota().getId() == null) {
            throw new RuntimeException("Debe especificar el id de la mascota");
        }
        if (cita.getVeterinario() == null || cita.getVeterinario().getId() == null) {
            throw new RuntimeException("Debe especificar el id del veterinario");
        }

        Long mascotaId = cita.getMascota().getId();
        Mascota mascota = mascotaRepository.findById(mascotaId)
                .orElseThrow(() -> new MascotaNoEncontradaException(mascotaId));

        Long veterinarioId = cita.getVeterinario().getId();
        Veterinario veterinario = veterinarioRepository.findById(veterinarioId)
                .orElseThrow(() -> new VeterinarioNoEncontradoException(veterinarioId));

        cita.setMascota(mascota);
        cita.setVeterinario(veterinario);

        if (cita.getEstado() == null) {
            cita.setEstado(EstadoCita.Programada);
        }

        Cita guardada = citaRepository.save(cita);
        logger.info("Cita agregada: ID = " + guardada.getId());
        return guardada;
    }

    @Transactional
    public Cita actualizar(Long id, Cita datos) {
        Cita existente = obtenerPorId(id);

        if (datos.getMascota() != null && datos.getMascota().getId() != null) {
            Long mascotaId = datos.getMascota().getId();
            Mascota mascota = mascotaRepository.findById(mascotaId)
                    .orElseThrow(() -> new MascotaNoEncontradaException(mascotaId));
            existente.setMascota(mascota);
        }

        if (datos.getVeterinario() != null && datos.getVeterinario().getId() != null) {
            Long veterinarioId = datos.getVeterinario().getId();
            Veterinario veterinario = veterinarioRepository.findById(veterinarioId)
                    .orElseThrow(() -> new VeterinarioNoEncontradoException(veterinarioId));
            existente.setVeterinario(veterinario);
        }

        if (datos.getEstado() != null) existente.setEstado(datos.getEstado());
        if (datos.getFecha() != null) existente.setFecha(datos.getFecha());
        if (datos.getMotivo() != null) existente.setMotivo(datos.getMotivo());

        Cita guardada = citaRepository.save(existente);
        logger.info("Cita actualizada: ID = " + id);
        return guardada;
    }

    @Transactional
    public void eliminar(Long id) {
        Cita existente = obtenerPorId(id);
        citaRepository.delete(existente);
        logger.info("Cita eliminada: ID = " + id);
    }
}
