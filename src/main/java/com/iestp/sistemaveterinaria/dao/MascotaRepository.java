package com.iestp.sistemaveterinaria.dao;

import com.iestp.sistemaveterinaria.modelo.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {

	List<Mascota> findAllByOrderByNombreAsc();

    List<Mascota> findByDuenoId(Long duenoId);
}