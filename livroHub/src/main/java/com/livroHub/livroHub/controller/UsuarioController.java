package com.livroHub.livroHub.controller;

import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import com.livroHub.livroHub.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/usuarios")
@CrossOrigin
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioEntity> getUsuarioPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.getUsuarioPorId(id));
    }

    @GetMapping("/todos")
    public ResponseEntity<List<UsuarioEntity>> getTodosUsuarios(){
        return ResponseEntity.ok(service.getTodosUsuarios());
    }

    @GetMapping
    public ResponseEntity<UsuarioEntity> getUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(service.getUsuarioPorEmail(email));
    }

    @PostMapping
    public ResponseEntity<Void> postUsuario(@RequestBody UsuarioEntity usuario){
        service.postUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorid(@PathVariable Long id){
        service.deletarUsuarioPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUsuarioPorId(@PathVariable Long id, @RequestBody UsuarioEntity usuario){
        service.updatePorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
