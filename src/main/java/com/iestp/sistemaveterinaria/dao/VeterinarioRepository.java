package com.iestp.sistemaveterinaria.dao;

import com.iestp.sistemaveterinaria.modelo.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {

    // Lista ordenada alfabéticamente por nombre
    List<Veterinario> findAllByOrderByNombreAsc();

    // Consultas específicas opcionales
    List<Veterinario> findByDisponibleTrue();
    List<Veterinario> findByEspecialidad(String especialidad);
}