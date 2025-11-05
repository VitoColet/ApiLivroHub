package com.livroHub.livroHub.resources.repositories;

import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioLivroRepository extends JpaRepository<UsuarioLivroEntity, Long> {
    List<UsuarioLivroEntity> findByUsuario_id(Long id);
}
