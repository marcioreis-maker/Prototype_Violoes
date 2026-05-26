package com.marcio.violoes.modelo;

public abstract class ViolaoBase implements ViolaoPrototype, Cloneable {

    protected String tipo;
    protected String descricao;
    protected int quantidadeCordas;
    protected CaracteristicasViolao caracteristicas;

    protected ViolaoBase(String tipo, String descricao, int quantidadeCordas, CaracteristicasViolao caracteristicas) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.quantidadeCordas = quantidadeCordas;
        this.caracteristicas = caracteristicas;
    }

    @Override
    public CaracteristicasViolao getCaracteristicas() {
        return caracteristicas;
    }

    @Override
    public String resumo() {
        return "Tipo: " + tipo +
                "\nDescricao: " + descricao +
                "\nQuantidade de cordas: " + quantidadeCordas +
                "\nCaracteristicas: " + caracteristicas;
    }
}
