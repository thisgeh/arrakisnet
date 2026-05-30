package br.com.fiap.arrakisnet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.arrakisnet.model.Missao;
import br.com.fiap.arrakisnet.repository.MissaoRepository;

@Service
public class MissaoService {
        @Autowired
    private MissaoRepository repository;

    public Missao createOrUpdate(Missao Missao) {
        return repository.save(Missao);
    }

    public Optional<Missao>findById(Long id) {
        return repository
                .findById(id);
    }

    public List<Missao>findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
