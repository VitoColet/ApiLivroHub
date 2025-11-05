package com.livroHub.livroHub.resources.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "avaliacoes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AvaliacaoEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_livro_usuario", referencedColumnName = "id")
    private UsuarioLivroEntity usuarioLivro;

    private String tituloAvaliacao;

    private String textoAvaliacao;

    private int notaLivro;
}
