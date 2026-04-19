package com.example.hexagonal.domain.model.exception;

public class PrecioInvalidoException extends RuntimeException {
    public PrecioInvalidoException(String mensaje) {
        super(mensaje);
    }
}
