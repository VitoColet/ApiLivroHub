package com.livroHub.livroHub.controller;

import com.livroHub.livroHub.resources.dto.UsuarioLivroDto;
import com.livroHub.livroHub.resources.entities.LivroEntity;
import com.livroHub.livroHub.resources.entities.StatusLivro;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import com.livroHub.livroHub.services.UsuarioLivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    @CrossOrigin
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> verificarStatus(@RequestParam String keyLivro,
                                                               @RequestParam Long id_usuario,
                                                               @RequestParam StatusLivro status){
        Optional<UsuarioLivroEntity> usuarioLivro = service.verificarUserLivro(keyLivro, id_usuario, status);

        Map<String, Object>resposta = new HashMap<>();

        if (usuarioLivro.isPresent()){
            resposta.put("existe" , true);
        }

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<UsuarioLivroEntity>> getTodosLivroPorIdEstatus(@RequestParam Long id, @RequestParam StatusLivro statusLivro){
        return ResponseEntity.ok(service.getTodosLivrosPorIdEstatus(id, statusLivro));
    }

    @PostMapping
    ResponseEntity<Void> postUsuarioLivro(@RequestBody UsuarioLivroDto usuarioLivroDto){
        service.inserirUsuarioLivro(usuarioLivroDto.getKeyLivro(), usuarioLivroDto.getId_usuario(), usuarioLivroDto.getStatus());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    ResponseEntity<Void> deleteUsuarioLivro(@RequestBody  UsuarioLivroDto usuarioLivroDto){
        service.deletarUsuarioLivro(usuarioLivroDto.getKeyLivro(),
                usuarioLivroDto.getId_usuario(),
                usuarioLivroDto.getStatus());
        return ResponseEntity.ok().build();
    }
}
