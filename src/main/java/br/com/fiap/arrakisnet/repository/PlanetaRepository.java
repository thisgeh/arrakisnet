package br.com.fiap.arrakisnet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.arrakisnet.model.Planeta;

public interface PlanetaRepository extends JpaRepository<Planeta, Long>{
    
}
