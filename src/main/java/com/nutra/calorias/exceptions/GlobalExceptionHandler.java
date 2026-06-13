package com.nutra.calorias.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(com.nutra.calorias.exceptions.ResourceNotFoundException.class)
    public ResponseEntity<com.nutra.calorias.exceptions.ErrorResponse> handleNotFound(com.nutra.calorias.exceptions.ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new com.nutra.calorias.exceptions.ErrorResponse(404, "Not Found", ex.getMessage(), LocalDateTime.now())
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<com.nutra.calorias.exceptions.ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new com.nutra.calorias.exceptions.ErrorResponse(400, "Bad Request", message, LocalDateTime.now())
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<com.nutra.calorias.exceptions.ErrorResponse> handleGeneral(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new com.nutra.calorias.exceptions.ErrorResponse(500, "Internal Server Error", ex.getMessage(), LocalDateTime.now())
        );
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<com.nutra.calorias.exceptions.ErrorResponse> handleDataIntegrity(org.springframework.dao.DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new com.nutra.calorias.exceptions.ErrorResponse(409, "Conflict",
                        "Não é possível excluir: existem registros de refeição vinculados a este item.",
                        LocalDateTime.now())
        );
    }

}