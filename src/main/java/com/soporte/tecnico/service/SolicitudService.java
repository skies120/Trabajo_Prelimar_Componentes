package com.soporte.tecnico.service;
import com.soporte.tecnico.model.Solicitud;
import java.util.List;

public interface SolicitudService {
Solicitud registrar(Solicitud solicitud); // Crea nueva solicitud
List<Solicitud> listar(); // Lista todas
Solicitud buscarPorId(Long id); // Busca por ID
Solicitud actualizar(Long id, Solicitud solicitud); // Actualiza datos
void eliminar(Long id); // Elimina solicitud
}
