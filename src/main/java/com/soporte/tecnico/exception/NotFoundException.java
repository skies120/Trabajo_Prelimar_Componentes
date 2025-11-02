package com.soporte.tecnico.exception;

public class NotFoundException extends RuntimeException {
public NotFoundException(String mensaje) {
super(mensaje);
}
}