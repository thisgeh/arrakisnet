package br.com.fiap.arrakisnet.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "espaconaves")
public class Espaconave {

    public Espaconave() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "nome_espaconave", length = 100, columnDefinition = "char(100)", 
    nullable = false)
    private String nome;

    @Column(name = "nome_modelo", length = 100, columnDefinition = "char(100)", 
    nullable = false)
    private String modelo;

    private String fabricante;
    private String tipoCombustivel;
    private String anoLancamento;
}