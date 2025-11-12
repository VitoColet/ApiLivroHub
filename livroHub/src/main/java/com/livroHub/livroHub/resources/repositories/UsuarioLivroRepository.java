package com.livroHub.livroHub.resources.repositories;

import com.livroHub.livroHub.resources.entities.LivroEntity;
import com.livroHub.livroHub.resources.entities.StatusLivro;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UsuarioLivroRepository extends JpaRepository<UsuarioLivroEntity, Long> {
    List<UsuarioLivroEntity> findByUsuario_id(Long id);

    Optional<UsuarioLivroEntity> findBylivro_KeyLivroAndUsuario_idAndStatusLivro(String livroKey,
                                                                                 Long id_usuario,
                                                                                 StatusLivro statusLivro);

    void deleteByLivro_keyLivroAndUsuario_idAndStatusLivro(String livroKey, Long id_usuario, StatusLivro statusLivro);

    List<UsuarioLivroEntity> findAllByUsuario_idAndStatusLivro(Long id, StatusLivro status);

}
