package com.repuestos.service;

import com.repuestos.dto.request.LoginRequest;
import com.repuestos.dto.request.RegisterRequest;
import com.repuestos.dto.response.AuthResponse;

/**
 * Servicio de autenticacion: login, registro y gestion de usuarios.
 */
public interface AuthService {

    AuthResponse login(LoginRequest request);

    AuthResponse register(RegisterRequest request);
}
