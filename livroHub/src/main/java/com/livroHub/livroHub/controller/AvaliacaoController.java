package com.livroHub.livroHub.controller;

import com.livroHub.livroHub.resources.entities.AvaliacaoEntity;
import com.livroHub.livroHub.services.AvaliacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RequestMapping ("/avaliacoes")
@RestController
public class AvaliacaoController {

    @Autowired
    private AvaliacaoService service;

    @GetMapping
    ResponseEntity<AvaliacaoEntity> getAvaliacaoPorKeyId(@RequestParam String keyLivro, @RequestParam Long id_usuario){
        return ResponseEntity.ok(service.getAvaliacaoPorKeyId(keyLivro, id_usuario));
    }

    @PostMapping
    ResponseEntity<Void> postAvaliacao(@RequestBody AvaliacaoEntity avaliacao){
        service.postAvaliacao(avaliacao);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    ResponseEntity<Void> deleteAvaliacaoPorKeyId(@RequestParam String keyLivro, @RequestParam Long id_usuario){
        service.deleteAvaliacaoPorKeyId(keyLivro, id_usuario);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    ResponseEntity<Void> updateAvaliacao(@RequestParam String keyLivro, @RequestParam Long id_usuario, @RequestBody AvaliacaoEntity novaAvaliacao){
        service.updateAvaliacaoPorKeyId(novaAvaliacao, keyLivro, id_usuario);
        return ResponseEntity.ok().build();
    }
}
