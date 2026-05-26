package com.marcio.violoes.superficial;

import com.marcio.violoes.modelo.CaracteristicasViolao;
import com.marcio.violoes.modelo.ViolaoBase;
import com.marcio.violoes.modelo.ViolaoPrototype;

public class ViolaoSuperficial extends ViolaoBase {

    public ViolaoSuperficial(String tipo, String descricao, int quantidadeCordas, CaracteristicasViolao caracteristicas) {
        super(tipo, descricao, quantidadeCordas, caracteristicas);
    }

    @Override
    public ViolaoPrototype clonar() {
        try {
            // Clonagem superficial: copia o violao, mas reaproveita as caracteristicas internas.
            return (ViolaoSuperficial) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Erro ao clonar violao superficial.", e);
        }
    }
}
