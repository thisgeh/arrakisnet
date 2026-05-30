package br.com.fiap.arrakisnet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.arrakisnet.model.Missao;

public interface MissaoRepository extends JpaRepository<Missao, Long>{
    
}
