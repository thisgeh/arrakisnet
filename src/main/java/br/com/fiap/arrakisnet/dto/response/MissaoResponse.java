package br.com.fiap.arrakisnet.dto.response;

import java.math.BigDecimal;

public class MissaoResponse {
    private Long id;
    private String missao;
    private String destino;
    private String status;
    private BigDecimal duracaoDias;
    private String relatorio;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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
