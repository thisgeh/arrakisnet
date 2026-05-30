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
@Table(name = "missoes")
public class Missao {

    public Missao() {
    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name= "nome_missao", length = 100, columnDefinition="char(100)", 
    nullable = false)
    private String missao;

    @Column(name = "nome_destino", length = 100, columnDefinition = "char(100)", 
    nullable = false)
    private String destino;
    
    private String status;
    private BigDecimal duracaoDias;
    private String relatorio;
}
