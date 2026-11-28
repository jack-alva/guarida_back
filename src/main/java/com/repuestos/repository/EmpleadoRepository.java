package com.repuestos.repository;

import com.repuestos.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    /** Evita asignar más de una ficha de empleado a la misma cuenta. */
    boolean existsByUsuario_IdUsuario(Long usuarioId);

    /** Verifica que el código de empleado sea único. */
    boolean existsByCodigoEmpleado(String codigoEmpleado);
    Optional<Empleado> findByUsuario_IdUsuario(Long usuarioId);
}
