package com.livroHub.livroHub.resources.repositories;

import com.livroHub.livroHub.resources.entities.AvaliacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvaliacaoRepository extends JpaRepository<AvaliacaoEntity, Long> {
    AvaliacaoEntity findByKeyLivroAndUsuarioId(String keyLivro, Long id_usuario);

    void deleteByKeyLivroAndUsuarioId(String livroKey, Long id_usuario);
}
