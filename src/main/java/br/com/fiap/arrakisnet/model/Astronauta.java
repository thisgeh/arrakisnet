package br.com.fiap.arrakisnet.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "astronautas")
public class Astronauta {

    public Astronauta() {
    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name= "nome_astronauta", length = 100, columnDefinition="char(100)", 
    nullable = false)
    private String nome;

    @Column(name = "agencia_espacial", length = 100, columnDefinition = "char(100)", 
    nullable = false)
    private String agencia;

    private String nacionalidade;
    private String patente;
    private BigDecimal idade;
}