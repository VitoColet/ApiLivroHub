package com.livroHub.livroHub.resources.repositories;

import com.livroHub.livroHub.resources.entities.LivroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<LivroEntity, Long>{

    LivroEntity findByKeyLivro(String key);

}
