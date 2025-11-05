package com.livroHub.livroHub.services;

import com.livroHub.livroHub.resources.entities.LivroEntity;
import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import com.livroHub.livroHub.resources.entities.UsuarioLivroEntity;
import com.livroHub.livroHub.resources.repositories.LivroRepository;
import com.livroHub.livroHub.resources.repositories.UsuarioLivroRepository;
import com.livroHub.livroHub.resources.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioLivroService {

    @Autowired
    private UsuarioLivroRepository usuarioLivroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LivroRepository livroRepository;

    public void inserirUsuarioLivro(String key, Long id_usuario){
        LivroEntity livro = livroRepository.findByKeyLivro(key);

        UsuarioEntity usuario = usuarioRepository.findById(id_usuario).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );

        UsuarioLivroEntity novoUsuarioLivro = UsuarioLivroEntity.builder()
                .livro(livro)
                .usuario(usuario)
                .build();

        usuarioLivroRepository.save(novoUsuarioLivro);
    }

    public List<UsuarioLivroEntity> getAllLivrosFromUsuarioById(Long id){
        return usuarioLivroRepository.findByUsuario_id(id);
    }

}
