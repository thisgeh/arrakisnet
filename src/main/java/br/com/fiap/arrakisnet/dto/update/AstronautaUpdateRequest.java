package br.com.fiap.arrakisnet.dto.update;

import java.math.BigDecimal;

public class AstronautaUpdateRequest {
    private String nome;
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
