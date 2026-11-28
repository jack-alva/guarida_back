package com.repuestos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Endpoint temporal para comprobar la conexión Angular → API → MySQL.
 * Para probarlo, inicia MySQL y Spring Boot, luego abre /test-conexion en Angular.
 * Al finalizar las pruebas, elimina esta clase y la ruta/pantalla de prueba del frontend.
 */
@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class ConnectionTestController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/conexion")
    public Map<String, Object> comprobarConexion() {
        Integer resultado = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        return Map.of(
                "api", "conectada",
                "baseDatos", resultado != null && resultado == 1 ? "conectada" : "sin respuesta",
                "mensaje", "La aplicación Angular llegó a Spring Boot y Spring Boot consultó MySQL.",
                "fechaHora", LocalDateTime.now()
        );
    }
}
