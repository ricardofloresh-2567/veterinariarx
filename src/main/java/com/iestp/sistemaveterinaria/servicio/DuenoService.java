package com.iestp.sistemaveterinaria.servicio;

import com.iestp.sistemaveterinaria.config.LoggerSistema;
import com.iestp.sistemaveterinaria.dao.DuenoRepository;
import com.iestp.sistemaveterinaria.excepciones.DuenoConMascotasException;
import com.iestp.sistemaveterinaria.excepciones.DuenoNoEncontradoException;
import com.iestp.sistemaveterinaria.excepciones.EmailDuplicadoException;
import com.iestp.sistemaveterinaria.modelo.Dueno;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DuenoService {

    private final DuenoRepository duenoRepository;
    private final LoggerSistema logger;

    public DuenoService(DuenoRepository duenoRepository, LoggerSistema logger) {
        this.duenoRepository = duenoRepository;
        this.logger = logger;
    }

    public List<Dueno> listar() {
        return duenoRepository.findAllByOrderByNombreAsc();
    }

    public Dueno obtenerPorId(Long id) {
        return duenoRepository.findById(id)
                .orElseThrow(() -> new DuenoNoEncontradoException(id));
    }

    @Transactional
    public Dueno crear(Dueno dueno) {
        validarTelefono(dueno.getTelefono());

        if (dueno.getEmail() == null || dueno.getEmail().isBlank()) {
            throw new RuntimeException("El email es obligatorio");
        }
        String emailNormalizado = dueno.getEmail().trim().toLowerCase();
        validarFormatoEmail(emailNormalizado);

        if (duenoRepository.existsByEmail(emailNormalizado)) {
            throw new EmailDuplicadoException(emailNormalizado);
        }
        dueno.setEmail(emailNormalizado);

        Dueno guardado = duenoRepository.save(dueno);
        logger.info("Dueño agregado: " + guardado.getNombre() + " " + guardado.getApellido()
                + " (ID = " + guardado.getId() + ")");
        return guardado;
    }

    @Transactional
    public Dueno actualizar(Long id, Dueno datos) {
        Dueno existente = obtenerPorId(id);

        if (datos.getEmail() != null && !datos.getEmail().isBlank()) {
            String nuevoEmail = datos.getEmail().trim().toLowerCase();
            validarFormatoEmail(nuevoEmail);

            if (!nuevoEmail.equalsIgnoreCase(existente.getEmail()) && duenoRepository.existsByEmail(nuevoEmail)) {
                throw new EmailDuplicadoException(nuevoEmail);
            }
            existente.setEmail(nuevoEmail);
        }

        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getApellido() != null) existente.setApellido(datos.getApellido());
        if (datos.getTelefono() != null) {
            validarTelefono(datos.getTelefono());
            existente.setTelefono(datos.getTelefono());
        }
        if (datos.getDireccion() != null) existente.setDireccion(datos.getDireccion());

        Dueno guardado = duenoRepository.save(existente);
        logger.info("Dueño actualizado: ID = " + id);
        return guardado;
    }

    @Transactional
    public void eliminar(Long id) {
        Dueno existente = obtenerPorId(id);

        try {
            duenoRepository.delete(existente);
            duenoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new DuenoConMascotasException(id);
        }
        logger.info("Dueño eliminado: " + existente.getNombre() + " " + existente.getApellido()
                + " (ID = " + id + ")");
    }

    private void validarTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d{9}")) {
            throw new RuntimeException("El teléfono debe tener 9 dígitos");
        }
    }

    private void validarFormatoEmail(String email) {
        if (!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new RuntimeException("El email no tiene un formato válido (ej: nombre@dominio.com)");
        }
    }
}
