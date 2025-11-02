package com.soporte.tecnico.service;
import com.soporte.tecnico.model.Solicitud;
import com.soporte.tecnico.exception.NotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
public class SolicitudServiceImpl implements SolicitudService {


private List<Solicitud> solicitudes = new ArrayList<>(); // Simula BD en memoria
private Long contador = 1L; // Generador simple de IDs


@Override
public Solicitud registrar(Solicitud solicitud) {
solicitud.setId(contador++); // Asigna ID autoincremental
solicitudes.add(solicitud); // Inserta en lista
return solicitud;
}


@Override
public List<Solicitud> listar() {
return solicitudes;
}


@Override
public Solicitud buscarPorId(Long id) {
return solicitudes.stream()
.filter(s -> s.getId().equals(id))
.findFirst()
.orElseThrow(() -> new NotFoundException("Solicitud no encontrada"));
}


@Override
public Solicitud actualizar(Long id, Solicitud solicitud) {
Solicitud existente = buscarPorId(id);
existente.setCliente(solicitud.getCliente());
existente.setTecnico(solicitud.getTecnico());
existente.setDescripcion(solicitud.getDescripcion());
existente.setEstado(solicitud.getEstado());
return existente;
}


@Override
public void eliminar(Long id) {
Solicitud existente = buscarPorId(id);
solicitudes.remove(existente);
}
}