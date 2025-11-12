package com.livroHub.livroHub.resources.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "avaliacoes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"key_livro", "usuario_id"})
        })
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AvaliacaoEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "usuario_id")
    private Long usuarioId;

    @Column (name = "key_livro")
    private String keyLivro;

    private String tituloAvaliacao;

    private String textoAvaliacao;

    private int notaLivro;
}
