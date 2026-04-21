package com.upeu.media.controller;

import com.upeu.media.dto.MediaRequest;
import com.upeu.media.entity.Media;
import com.upeu.media.service.MediaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService service;

    @GetMapping
    public List<Media> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Media buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/referencia/{entidad}/{referenciaId}")
    public List<Media> buscarPorReferencia(@PathVariable String entidad,
                                           @PathVariable Long referenciaId) {
        return service.buscarPorReferencia(referenciaId, entidad);
    }

    @PostMapping
    public ResponseEntity<Media> crear(@Valid @RequestBody MediaRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/instancia")
    public Map<String, String> instancia() {
        return Map.of("servicio", "media", "status", "UP");
    }
}
