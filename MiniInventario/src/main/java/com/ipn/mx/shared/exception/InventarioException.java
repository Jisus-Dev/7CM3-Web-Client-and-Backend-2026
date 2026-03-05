package com.ipn.mx.shared.exception;

public class InventarioException extends RuntimeException {
    public InventarioException(String mensaje) {
        super("Error en el sistema de inventario: " + mensaje);
    }
}