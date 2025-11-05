package com.livroHub.livroHub.controller;

import com.livroHub.livroHub.resources.dto.UsuarioLivroDto;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import com.livroHub.livroHub.services.UsuarioLivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario_livro")
@CrossOrigin
public class UsuarioLivroController {

    @Autowired
    private UsuarioLivroService service;

    @GetMapping("/{id}")
    ResponseEntity<List<UsuarioLivroEntity>> findAllLivrosFromUsuarioById(@PathVariable Long id){
        return ResponseEntity.ok(service.getAllLivrosFromUsuarioById(id));
    }

    @PostMapping
    ResponseEntity<Void> postUsuarioLivro(@RequestBody UsuarioLivroDto usuarioLivroDto){
        service.inserirUsuarioLivro(usuarioLivroDto.getKeyLivro(), usuarioLivroDto.getId_usuario());
        return ResponseEntity.ok().build();
    }
}
