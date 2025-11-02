package com.soporte.tecnico.controller;
import com.soporte.tecnico.model.Solicitud;
import com.soporte.tecnico.service.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public Solicitud registrar(@Valid @RequestBody Solicitud solicitud) {
        return solicitudService.registrar(solicitud);
    }

    @GetMapping
    public List<Solicitud> listar() {
        return solicitudService.listar();
    }

    @GetMapping("/{id}")
    public Solicitud buscarPorId(@PathVariable Long id) {
        return solicitudService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Solicitud actualizar(@PathVariable Long id, @Valid @RequestBody Solicitud solicitud) {
        return solicitudService.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
    }
}
