package br.com.fiap.arrakisnet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.arrakisnet.model.Planeta;
import br.com.fiap.arrakisnet.repository.PlanetaRepository;

@Service
public class PlanetaService {
    @Autowired
    private PlanetaRepository repository;

    public Planeta createOrUpdate(Planeta planeta) {
        return repository.save(planeta);
    }

    public Optional<Planeta> findById(Long id) {
        return repository.findById(id);
    }

    public List<Planeta> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
