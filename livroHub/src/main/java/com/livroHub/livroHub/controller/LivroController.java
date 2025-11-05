package com.livroHub.livroHub.controller;

import com.livroHub.livroHub.resources.entities.LivroEntity;
import com.livroHub.livroHub.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping ("/livros")
@RestController
@CrossOrigin
public class LivroController {

    @Autowired
    private LivroService service;

    @PostMapping
    public ResponseEntity<Void> postLivro(@RequestBody LivroEntity livro){
        service.inserirLivro(livro);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroEntity> getLivroPorKey(@PathVariable Long id){
        return ResponseEntity.ok(service.getLivroPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivroPorKey(@PathVariable Long id){
        service.deletarLivroPorId(id);
        return ResponseEntity.ok().build();
    }

}
