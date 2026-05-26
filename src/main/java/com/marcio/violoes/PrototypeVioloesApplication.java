package com.marcio.violoes;

import com.marcio.violoes.modelo.ViolaoPrototype;
import com.marcio.violoes.prototype.FabricaPrototiposViolao;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrototypeVioloesApplication {

    public static void main(String[] args) {
        FabricaPrototiposViolao fabrica = new FabricaPrototiposViolao();

        System.out.println("Tipos disponiveis na fabrica:");
        System.out.println(fabrica.listarTipos());

        String tipoEscolhido = "folk";

        executarClonagemSuperficial(fabrica, tipoEscolhido);
        executarClonagemProfunda(fabrica, tipoEscolhido);
    }

    private static void executarClonagemSuperficial(FabricaPrototiposViolao fabrica, String tipoEscolhido) {
        System.out.println("\n=== Clonagem Superficial ===");

        // O cliente escolhe um tipo e a fabrica retorna clones do prototipo cadastrado.
        ViolaoPrototype primeiroClone = fabrica.criarViolaoSuperficial(tipoEscolhido);
        ViolaoPrototype segundoClone = fabrica.criarViolaoSuperficial(tipoEscolhido);

        System.out.println("\nViolao escolhido pelo cliente:");
        System.out.println(primeiroClone.resumo());

        // Na clonagem superficial, o objeto interno de caracteristicas fica compartilhado.
        primeiroClone.getCaracteristicas().setObservacao("Alteracao feita no primeiro clone superficial.");

        System.out.println("\nDepois de alterar as caracteristicas do primeiro clone:");
        System.out.println("Primeiro clone:");
        System.out.println(primeiroClone.resumo());

        System.out.println("\nSegundo clone do mesmo prototipo:");
        System.out.println(segundoClone.resumo());
    }

    private static void executarClonagemProfunda(FabricaPrototiposViolao fabrica, String tipoEscolhido) {
        System.out.println("\n=== Clonagem Profunda ===");

        // O cliente escolhe o mesmo tipo, agora usando prototipos com clonagem profunda.
        ViolaoPrototype primeiroClone = fabrica.criarViolaoProfundo(tipoEscolhido);
        ViolaoPrototype segundoClone = fabrica.criarViolaoProfundo(tipoEscolhido);

        System.out.println("\nViolao escolhido pelo cliente:");
        System.out.println(primeiroClone.resumo());

        // Na clonagem profunda, o objeto interno tambem e copiado e os clones ficam independentes.
        primeiroClone.getCaracteristicas().setObservacao("Alteracao feita no primeiro clone profundo.");

        System.out.println("\nDepois de alterar as caracteristicas do primeiro clone:");
        System.out.println("Primeiro clone:");
        System.out.println(primeiroClone.resumo());

        System.out.println("\nSegundo clone do mesmo prototipo:");
        System.out.println(segundoClone.resumo());
    }
}
