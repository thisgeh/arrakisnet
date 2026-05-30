package br.com.fiap.arrakisnet.dto.create;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EspaconaveCreateRequest {
    @NotNull
    @Size(min=5, message="Nome da espaçonave deve ter no mínimo 5 caracteres")
    private String nome;

    @NotNull
    @Size(min = 3, message = "Modelo da espaçonave deve ter no mínimo 3 caracteres")
    private String modelo;

    private String fabricante;
    private String tipoCombustivel;
    private String anoLancamento;
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getFabricante() {
        return fabricante;
    }
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    public String getTipoCombustivel() {
        return tipoCombustivel;
    }
    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
    public String getAnoLancamento() {
        return anoLancamento;
    }
    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    
}
