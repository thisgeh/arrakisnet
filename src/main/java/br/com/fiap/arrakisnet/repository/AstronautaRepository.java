package br.com.fiap.arrakisnet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.arrakisnet.model.Astronauta;

public interface AstronautaRepository extends JpaRepository<Astronauta, Long>{
    
}
