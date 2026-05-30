package br.com.fiap.arrakisnet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.arrakisnet.model.Astronauta;
import br.com.fiap.arrakisnet.repository.AstronautaRepository;

@Service
public class AstronautaService {
    @Autowired
    private AstronautaRepository repository;

    public Astronauta createOrUpdate(Astronauta astronauta) {
        return repository.save(astronauta);
    }

    public Optional<Astronauta>findById(Long id) {
        return repository.findById(id);
    }

    public List<Astronauta>findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}