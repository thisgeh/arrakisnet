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
@Table(name = "planetas")
public class Planeta {
    
    public Planeta(){

    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name= "nome_planeta", length = 100, columnDefinition="char(100)", 
    nullable = false)
    private String nome;

    @Column(name = "tipo_terreno", length = 100, columnDefinition = "char(100)", 
    nullable = false)
    private String tipoTerreno;
    
    private String distanciaTerra;
    private String tamanho;
    private String elegivelMissao;
}
