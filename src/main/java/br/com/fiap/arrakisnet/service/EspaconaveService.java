package br.com.fiap.arrakisnet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.arrakisnet.model.Espaconave;
import br.com.fiap.arrakisnet.repository.EspaconaveRepository;

@Service
public class EspaconaveService {
    @Autowired
    private EspaconaveRepository repository;

    public Espaconave createOrUpdate(Espaconave espaconave) {
        return repository.save(espaconave);
    }

    public Optional<Espaconave>findById(Long id) {
        return repository
                .findById(id);
    }

    public List<Espaconave>findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
