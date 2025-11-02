package com.soporte.tecnico.model; // Indica el paquete donde se encuentra esta clase
import jakarta.validation.constraints.NotBlank; // Validación para campos obligatorios
import lombok.Data; // Genera getters, setters y otros automáticamente


@Data // Anotación Lombok para reducir código boilerplate
public class Cliente {


private Long id; // Identificador único del cliente


@NotBlank(message = "El nombre es obligatorio") // Valida campo vacío
private String nombre; // Nombre del cliente


@NotBlank(message = "El correo es obligatorio") // Valida correo vacío
private String correo; // Correo del cliente
}