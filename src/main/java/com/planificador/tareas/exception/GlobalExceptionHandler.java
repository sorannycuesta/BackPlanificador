package com.planificador.tareas.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.stream.Collectors;

// Convierte los errores en JSON { "message": "..." }, que es lo que lee el front (api.js)
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Datos que no cumplen las validaciones de Task (@NotBlank, @Size, @Pattern...)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(" · "));
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }

    // JSON mal formado o fecha con formato incorrecto
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleUnreadable(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "message", "El cuerpo de la petición no es válido. Revisa el formato (la fecha debe ser AAAA-MM-DD)."));
    }

    // Errores lanzados a propósito, como "La tarea no existe" (404)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleStatus(ResponseStatusException ex) {
        String reason = ex.getReason() != null ? ex.getReason() : "Error en la petición";
        return ResponseEntity.status(ex.getStatusCode()).body(Map.of("message", reason));
    }
}