package com.iestp.sistemaveterinaria.dao;

import com.iestp.sistemaveterinaria.modelo.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DuenoRepository extends JpaRepository<Dueno, Long> {

	List<Dueno> findAllByOrderByNombreAsc();

    // Búsqueda por email
    Optional<Dueno> findByEmail(String email);

    // Validación rápida de existencia de email
    boolean existsByEmail(String email);
}