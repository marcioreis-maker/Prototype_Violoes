package com.marcio.violoes.modelo;

public class CaracteristicasViolao {

    private String tipoCordas;
    private String corpo;
    private String indicacao;
    private String observacao;

    public CaracteristicasViolao(String tipoCordas, String corpo, String indicacao, String observacao) {
        this.tipoCordas = tipoCordas;
        this.corpo = corpo;
        this.indicacao = indicacao;
        this.observacao = observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    // Usado na clonagem profunda para copiar tambem o objeto interno.
    public CaracteristicasViolao clonar() {
        return new CaracteristicasViolao(tipoCordas, corpo, indicacao, observacao);
    }

    @Override
    public String toString() {
        return "cordas='" + tipoCordas + '\'' +
                ", corpo='" + corpo + '\'' +
                ", indicacao='" + indicacao + '\'' +
                ", observacao='" + observacao + '\'';
    }
}
