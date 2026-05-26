package com.marcio.violoes.modelo;

public interface ViolaoPrototype {

    // Contrato do Prototype: todo violao deve saber gerar uma copia de si mesmo.
    ViolaoPrototype clonar();

    CaracteristicasViolao getCaracteristicas();

    String resumo();
}
