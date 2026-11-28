package com.repuestos.repository;

import com.repuestos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    /** Busca la cuenta usando el correo que el usuario escribe al iniciar sesión. */
    Optional<Usuario> findByCorreo(String correo);

    /** Comprueba duplicados antes de registrar una cuenta nueva. */
    boolean existsByCorreo(String correo);
}
