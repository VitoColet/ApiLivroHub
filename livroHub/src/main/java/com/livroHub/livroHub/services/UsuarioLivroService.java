package com.livroHub.livroHub.services;

import com.livroHub.livroHub.resources.entities.LivroEntity;
import com.livroHub.livroHub.resources.entities.StatusLivro;
import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import com.livroHub.livroHub.resources.repositories.LivroRepository;
import com.livroHub.livroHub.resources.repositories.UsuarioLivroRepository;
import com.livroHub.livroHub.resources.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioLivroService {

    @Autowired
    private UsuarioLivroRepository usuarioLivroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LivroRepository livroRepository;

    public Optional<UsuarioLivroEntity> verificarUserLivro(String keyLivro, Long id_usuario, StatusLivro statusLivro){
        return usuarioLivroRepository.findBylivro_KeyLivroAndUsuario_idAndStatusLivro(keyLivro, id_usuario, statusLivro);
    }

    public void inserirUsuarioLivro(String key, Long id_usuario, StatusLivro status){
        LivroEntity livro = livroRepository.findByKeyLivro(key);

        UsuarioEntity usuario = usuarioRepository.findById(id_usuario).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );

        UsuarioLivroEntity novoUsuarioLivro = UsuarioLivroEntity.builder()
                .livro(livro)
                .usuario(usuario)
                .statusLivro(status)
                .build();

        usuarioLivroRepository.save(novoUsuarioLivro);
    }

    public List<UsuarioLivroEntity> getAllLivrosFromUsuarioById(Long id){
        return usuarioLivroRepository.findByUsuario_id(id);
    }

    @Transactional
    public void deletarUsuarioLivro(String livroKey, Long id_usuario, StatusLivro statusLivro){
        usuarioLivroRepository.deleteByLivro_keyLivroAndUsuario_idAndStatusLivro(livroKey, id_usuario, statusLivro);
    }

    public List<UsuarioLivroEntity> getTodosLivrosPorIdEstatus(Long id, StatusLivro status){
        return usuarioLivroRepository.findAllByUsuario_idAndStatusLivro(id, status);
    }

}
