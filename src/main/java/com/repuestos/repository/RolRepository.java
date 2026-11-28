package com.repuestos.repository;

import com.repuestos.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {
    /** Permite recuperar el rol CLIENTE al registrar una cuenta pública. */
    Optional<Rol> findByNombre(String nombre);
}
