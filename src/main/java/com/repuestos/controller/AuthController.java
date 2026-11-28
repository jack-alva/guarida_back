package com.repuestos.controller;

import com.repuestos.dto.request.LoginRequest;
import com.repuestos.dto.request.RegisterRequest;
import com.repuestos.dto.response.AuthResponse;
import com.repuestos.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/** Expone los endpoints públicos para iniciar sesión y registrar clientes.
 * Prueba el registro con POST /api/auth/register y luego inicia sesión con POST /api/auth/login.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

}
