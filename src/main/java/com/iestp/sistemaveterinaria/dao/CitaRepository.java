package com.iestp.sistemaveterinaria.dao;

import com.iestp.sistemaveterinaria.modelo.Cita;
import com.iestp.sistemaveterinaria.modelo.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    // Lista ordenada por fecha de forma ascendente
    List<Cita> findAllByOrderByFechaAsc();

    List<Cita> findByMascotaId(Long mascotaId);
    List<Cita> findByVeterinarioId(Long veterinarioId);
    List<Cita> findByEstado(EstadoCita estado);
    List<Cita> findByFechaBetween(String inicio, String fin);
}
