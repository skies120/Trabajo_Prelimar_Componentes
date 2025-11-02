package com.soporte.tecnico.model;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Solicitud {
   private Long id; // Identificador único de la solicitud
   @NotNull(message = "Debe indicar un cliente")
   private Cliente cliente;
   
   @NotNull(message = "Debe asignarse un técnico")
   private Tecnico tecnico;
   
   @NotBlank(message = "La descripción es obligatoria")
   private String descripcion; // Problema reportado
   
   private String estado = "PENDIENTE"; // Estado inicial por defecto 
}
