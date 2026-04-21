package com.upeu.media.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nombre;

    @NotBlank
    @Column(nullable = false)
    private String url;

    private String tipo; // IMAGE, VIDEO, DOCUMENT

    private Long referenciaId; // id del producto, categoria, etc.

    private String referenciaEntidad; // "producto", "categoria"

    @Builder.Default
    private LocalDateTime fechaSubida = LocalDateTime.now();

    @Column(nullable = false)
    @Builder.Default
    private Boolean activo = true;
}
