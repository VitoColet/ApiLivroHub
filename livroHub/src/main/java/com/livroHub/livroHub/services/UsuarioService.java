package com.livroHub.livroHub.services;

import com.livroHub.livroHub.resources.entities.UsuarioEntity;
import com.livroHub.livroHub.resources.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public UsuarioEntity getUsuarioPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado")
        );
    }

    public UsuarioEntity getUsuarioPorEmail(String email){
        return repository.findByEmail(email);
    }

    public List<UsuarioEntity> getTodosUsuarios(){
        return repository.findAll();
    }

    public void postUsuario(UsuarioEntity usuario){
        repository.save(usuario);
    }

    public void deletarUsuarioPorId(Long id){
        repository.deleteById(id);
    }

    public void updatePorId(Long id, UsuarioEntity novasInfos){
        UsuarioEntity usuarioReserva = repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Usuário não encontrado")
                );

        UsuarioEntity novoUsuario = UsuarioEntity.builder()
                .id(id)
                .nome(novasInfos.getNome() == null ? usuarioReserva.getNome() : novasInfos.getNome())
                .email(novasInfos.getEmail() == null ? usuarioReserva.getEmail() : novasInfos.getEmail())
                .senha(novasInfos.getSenha() == null ? usuarioReserva.getSenha() : novasInfos.getSenha())
                .dataNascimento(novasInfos.getDataNascimento() == null ? usuarioReserva.getDataNascimento() : novasInfos.getDataNascimento())
                .build();

        repository.save(novoUsuario);

    }
}
