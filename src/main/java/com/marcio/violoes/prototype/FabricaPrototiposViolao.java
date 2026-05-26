package com.marcio.violoes.prototype;

import com.marcio.violoes.modelo.CaracteristicasViolao;
import com.marcio.violoes.modelo.ViolaoPrototype;
import com.marcio.violoes.profunda.ViolaoProfundo;
import com.marcio.violoes.superficial.ViolaoSuperficial;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FabricaPrototiposViolao {

    private final Map<String, ViolaoPrototype> prototiposSuperficiais = new LinkedHashMap<>();
    private final Map<String, ViolaoPrototype> prototiposProfundos = new LinkedHashMap<>();

    public FabricaPrototiposViolao() {
        registrarPrototipos();
    }

    public ViolaoPrototype criarViolaoSuperficial(String tipo) {
        return clonarPrototipo(prototiposSuperficiais, tipo);
    }

    public ViolaoPrototype criarViolaoProfundo(String tipo) {
        return clonarPrototipo(prototiposProfundos, tipo);
    }

    public Set<String> listarTipos() {
        return prototiposSuperficiais.keySet();
    }

    private ViolaoPrototype clonarPrototipo(Map<String, ViolaoPrototype> prototipos, String tipo) {
        ViolaoPrototype prototipo = prototipos.get(tipo.toLowerCase());

        if (prototipo == null) {
            throw new IllegalArgumentException("Tipo de violao nao encontrado: " + tipo);
        }

        // Ponto central do Prototype: a fabrica clona um prototipo em vez de montar o objeto do zero.
        return prototipo.clonar();
    }

    private void registrarPrototipos() {
        registrar("classico",
                "Violao Classico",
                "Modelo acustico de custo mais baixo, leve e indicado para iniciantes.",
                6,
                "nylon",
                "classico acustico",
                "iniciantes",
                "Facil de encontrar e confortavel.");

        registrar("folk",
                "Violao Folk",
                "Modelo popular com corpo maior e som mais encorpado.",
                6,
                "aco",
                "maior e acinturado",
                "pop e rock",
                "Pode ser eletrico ou eletroacustico.");

        registrar("flet",
                "Violao Flet",
                "Modelo com caixa acustica fina e timbre mais suave.",
                6,
                "nylon",
                "fino e plano",
                "musicos profissionais",
                "Normalmente eletrico e precisa de amplificacao.");

        registrar("jumbo",
                "Violao Jumbo",
                "Modelo com corpo largo, base arredondada e som grave.",
                6,
                "aco",
                "largo e arredondado",
                "som grave e encorpado",
                "Ficou famoso com Elvis Presley.");

        registrar("7 cordas",
                "Violao 7 Cordas",
                "Modelo brasileiro indicado para choro e samba.",
                7,
                "nylon ou aco",
                "semelhante ao classico",
                "choro e samba",
                "A setima corda costuma ser afinada de forma mais grave.");

        registrar("12 cordas",
                "Violao 12 Cordas",
                "Modelo com cordas agrupadas em duplas e ressonancia plena.",
                12,
                "aco",
                "semelhante ao classico",
                "musicos com tecnica e pratica",
                "Exige pressionar duas cordas simultaneamente.");

        registrar("zero",
                "Violao Zero",
                "Modelo Parlor menor, confortavel para tocar por bastante tempo.",
                6,
                "variavel",
                "pequeno",
                "uso casual",
                "Menor entre os modelos zero, duplo zero e triplo zero.");

        registrar("duplo zero",
                "Violao Duplo Zero",
                "Modelo Parlor um pouco maior e com boa sonoridade.",
                6,
                "variavel",
                "medio pequeno",
                "fingerstyle",
                "Maior que o zero e indicado para tecnicas de fingerstyle.");

        registrar("triplo zero",
                "Violao Triplo Zero",
                "Modelo Parlor de tamanho intermediario e timbre peculiar.",
                6,
                "variavel",
                "intermediario",
                "uso casual e estudo",
                "Gera um timbre mais peculiar.");
    }

    private void registrar(String chave, String tipo, String descricao, int quantidadeCordas,
                           String tipoCordas, String corpo, String indicacao, String observacao) {
        CaracteristicasViolao caracteristicasSuperficiais =
                new CaracteristicasViolao(tipoCordas, corpo, indicacao, observacao);

        CaracteristicasViolao caracteristicasProfundas =
                new CaracteristicasViolao(tipoCordas, corpo, indicacao, observacao);

        prototiposSuperficiais.put(chave, new ViolaoSuperficial(
                tipo, descricao, quantidadeCordas, caracteristicasSuperficiais));

        prototiposProfundos.put(chave, new ViolaoProfundo(
                tipo, descricao, quantidadeCordas, caracteristicasProfundas));
    }
}
