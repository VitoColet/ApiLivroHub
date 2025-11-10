package com.livroHub.livroHub.resources.dto;

import com.livroHub.livroHub.resources.entities.StatusLivro;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioLivroDto {
    private String keyLivro;
    private Long id_usuario;
    private StatusLivro status;
}
