package br.com.fiap.arrakisnet.dto.create;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MissaoCreateRequest {
    @NotNull
    @Size(min=5, message="Nome da missão deve ter no mínimo 5 caracteres")
    private String missao;
    
    @Size(min = 3, message = "Nome do destino deve ter no mínimo 3 caracteres")
    private String destino;

    private String status;
    private BigDecimal duracaoDias;
    private String relatorio;
    
    public String getMissao() {
        return missao;
    }
    public void setMissao(String missao) {
        this.missao = missao;
    }
    public String getDestino() {
        return destino;
    }
    public void setDestino(String destino) {
        this.destino = destino;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public BigDecimal getDuracaoDias() {
        return duracaoDias;
    }
    public void setDuracaoDias(BigDecimal duracaoDias) {
        this.duracaoDias = duracaoDias;
    }
    public String getRelatorio() {
        return relatorio;
    }
    public void setRelatorio(String relatorio) {
        this.relatorio = relatorio;
    }
}
