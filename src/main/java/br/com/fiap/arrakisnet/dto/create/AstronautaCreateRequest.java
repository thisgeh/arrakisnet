package br.com.fiap.arrakisnet.dto.create;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AstronautaCreateRequest {
    @NotNull
    @Size(min=3, message="Nome do astronauta deve ter no mínimo 3 caracteres")
    private String nome;
    
    @Size(min=3, message="Nome da agencia deve ter no mínimo 3 caracteres")
    private String agencia;

    private String nacionalidade;
    private String patente;
    private BigDecimal idade;

    public BigDecimal getIdade() {
        return idade;
    }
    public void setIdade(BigDecimal idade) {
        this.idade = idade;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getAgencia() {
        return agencia;
    }
    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }
    public String getNacionalidade() {
        return nacionalidade;
    }
    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
    public String getPatente() {
        return patente;
    }
    public void setPatente(String patente) {
        this.patente = patente;
    }
}
