package com.livroHub.livroHub.resources.entities;

import jakarta.persistence.*;
import lombok.*;

import javax.naming.StringRefAddr;

@Entity
@Table (name = "livros")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LivroEntity {

    @Id
    private String keyLivro;

    private String titulo;

    private String autor;

    private String editora;

    private Integer anoLancamento;

    private String idCapa;

    private String apiOrigem;

}
