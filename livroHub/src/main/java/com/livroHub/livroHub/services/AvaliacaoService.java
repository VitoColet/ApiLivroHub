package com.livroHub.livroHub.services;

import com.livroHub.livroHub.resources.entities.AvaliacaoEntity;
import com.livroHub.livroHub.resources.repositories.AvaliacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AvaliacaoService {

    @Autowired
    private AvaliacaoRepository repository;

    public AvaliacaoEntity getAvaliacaoPorKeyId(String livroKey, Long id){
        return repository.findByKeyLivroAndUsuarioId(livroKey, id);
    }

    public void postAvaliacao(AvaliacaoEntity avaliacao){
        repository.save(avaliacao);
    }

    @Transactional
    public void deleteAvaliacaoPorKeyId(String keyLivro, Long id_usuario){
        repository.deleteByKeyLivroAndUsuarioId(keyLivro, id_usuario);
    }

    public void updateAvaliacaoPorKeyId(AvaliacaoEntity avaliacaoNovosDados, String keyLivro, Long id_usuario){
        AvaliacaoEntity avaliacaoReserva = repository.findByKeyLivroAndUsuarioId(keyLivro, id_usuario);

        AvaliacaoEntity novaAvaliacao = AvaliacaoEntity.builder()
                .id(avaliacaoReserva.getId())
                .usuarioId(avaliacaoNovosDados.getUsuarioId() == null ? avaliacaoReserva.getUsuarioId() : avaliacaoNovosDados.getUsuarioId())
                .keyLivro(avaliacaoNovosDados.getKeyLivro() == null ? avaliacaoReserva.getKeyLivro() : avaliacaoNovosDados.getKeyLivro())
                .tituloAvaliacao(avaliacaoNovosDados.getTituloAvaliacao() == null ? avaliacaoReserva.getTituloAvaliacao() : avaliacaoNovosDados.getTituloAvaliacao())
                .textoAvaliacao(avaliacaoNovosDados.getTextoAvaliacao() == null ? avaliacaoReserva.getTextoAvaliacao() : avaliacaoNovosDados.getTextoAvaliacao())
                .build();

        repository.save(novaAvaliacao);
    }

}
