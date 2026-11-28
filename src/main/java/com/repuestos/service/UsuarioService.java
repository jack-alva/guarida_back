package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Usuario;
import com.repuestos.dto.request.UsuarioRequest;
import java.util.List;

public interface UsuarioService {
    /** Lista cuentas para uso interno; el controller elimina el hash antes de responder. */
    List<Usuario> findAll();
    @NonNull Usuario findById(@NonNull Long id);
    /** Crea una cuenta administrativa cifrando la contraseña antes de guardarla. */
    Usuario save(UsuarioRequest request);
    /** Actualiza la cuenta y vuelve a cifrar la contraseña recibida. */
    Usuario update(@NonNull Long id, UsuarioRequest request);
    void deleteById(@NonNull Long id);
}
