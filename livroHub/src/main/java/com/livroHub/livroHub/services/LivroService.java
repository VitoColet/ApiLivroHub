package com.livroHub.livroHub.services;

import com.livroHub.livroHub.resources.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.livroHub.livroHub.resources.entities.LivroEntity;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public void inserirLivro(LivroEntity livro){
        repository.save(livro);
    }

    public LivroEntity getLivroPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Livro não encontrado.")
        );
    }

    public void deletarLivroPorId(Long id){
        repository.deleteById(id);
    }

}
