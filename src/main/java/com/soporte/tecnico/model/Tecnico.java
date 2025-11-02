package com.soporte.tecnico.model;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Tecnico {
    private Long id;


@NotBlank(message = "El nombre es obligatorio")
private String nombre;


@NotBlank(message = "La especialidad es obligatoria")
private String especialidad; // Área técnica del soporte
}
