package br.com.fiap.arrakisnet.dto.update;

public class PlanetaUpdateRequest {
    private String nome;
    private String tipoTerreno;
    private String distanciaTerra;
    private String tamanho;
    private String elegivelMissao;
    
    public String getElegivelMissao() {
        return elegivelMissao;
    }
    public void setElegivelMissao(String elegivelMissao) {
        this.elegivelMissao = elegivelMissao;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTipoTerreno() {
        return tipoTerreno;
    }
    public void setTipoTerreno(String tipoTerreno) {
        this.tipoTerreno = tipoTerreno;
    }
    public String getDistanciaTerra() {
        return distanciaTerra;
    }
    public void setDistanciaTerra(String distanciaTerra) {
        this.distanciaTerra = distanciaTerra;
    }
    public String getTamanho() {
        return tamanho;
    }
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}
