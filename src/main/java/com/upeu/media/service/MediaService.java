package com.upeu.media.service;

import com.upeu.media.dto.MediaRequest;
import com.upeu.media.entity.Media;
import com.upeu.media.repository.MediaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaRepository repo;

    public List<Media> listar() {
        return repo.findByActivoTrue();
    }

    public Media buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Media no encontrado: " + id));
    }

    public List<Media> buscarPorReferencia(Long referenciaId, String entidad) {
        return repo.findByReferenciaIdAndReferenciaEntidad(referenciaId, entidad);
    }

    public Media crear(MediaRequest req) {
        return repo.save(Media.builder()
                .nombre(req.getNombre())
                .url(req.getUrl())
                .tipo(req.getTipo())
                .referenciaId(req.getReferenciaId())
                .referenciaEntidad(req.getReferenciaEntidad())
                .build());
    }

    public void eliminar(Long id) {
        Media m = buscarPorId(id);
        m.setActivo(false);
        repo.save(m);
    }
}
