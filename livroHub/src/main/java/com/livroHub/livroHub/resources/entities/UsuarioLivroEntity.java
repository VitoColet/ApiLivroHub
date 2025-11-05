package com.livroHub.livroHub.resources.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "livro_usuario")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioLivroEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "key_livro", referencedColumnName = "keyLivro")
    private LivroEntity livro;

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id")
    private UsuarioEntity usuario;

}
