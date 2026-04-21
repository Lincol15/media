package com.upeu.media.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MediaRequest {

    @NotBlank
    private String nombre;

    @NotBlank
    private String url;

    private String tipo;

    private Long referenciaId;

    private String referenciaEntidad;
}
