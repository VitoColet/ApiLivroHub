package com.livroHub.livroHub.resources.repositories;

import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

    UsuarioEntity findByEmail(String email);

}
