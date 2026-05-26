package com.marcio.violoes.profunda;

import com.marcio.violoes.modelo.CaracteristicasViolao;
import com.marcio.violoes.modelo.ViolaoBase;
import com.marcio.violoes.modelo.ViolaoPrototype;

public class ViolaoProfundo extends ViolaoBase {

    public ViolaoProfundo(String tipo, String descricao, int quantidadeCordas, CaracteristicasViolao caracteristicas) {
        super(tipo, descricao, quantidadeCordas, caracteristicas);
    }

    @Override
    public ViolaoPrototype clonar() {
        try {
            // Clonagem profunda: copia o violao e cria uma nova copia das caracteristicas internas.
            ViolaoProfundo clone = (ViolaoProfundo) super.clone();
            clone.caracteristicas = this.caracteristicas.clonar();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Erro ao clonar violao profundo.", e);
        }
    }
}
