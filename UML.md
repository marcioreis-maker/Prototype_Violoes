# UML - Prototype Violoes

```mermaid
classDiagram
    class PrototypeVioloesApplication {
        +main(String[] args)
    }

    class FabricaPrototiposViolao {
        -Map~String, ViolaoPrototype~ prototiposSuperficiais
        -Map~String, ViolaoPrototype~ prototiposProfundos
        +criarViolaoSuperficial(String tipo) ViolaoPrototype
        +criarViolaoProfundo(String tipo) ViolaoPrototype
        +listarTipos() Set~String~
    }

    class ViolaoPrototype {
        <<interface>>
        +clonar() ViolaoPrototype
        +getCaracteristicas() CaracteristicasViolao
        +resumo() String
    }

    class ViolaoBase {
        <<abstract>>
        #String tipo
        #String descricao
        #int quantidadeCordas
        #CaracteristicasViolao caracteristicas
        +getCaracteristicas() CaracteristicasViolao
        +resumo() String
    }

    class ViolaoSuperficial {
        +clonar() ViolaoPrototype
    }

    class ViolaoProfundo {
        +clonar() ViolaoPrototype
    }

    class CaracteristicasViolao {
        -String tipoCordas
        -String corpo
        -String indicacao
        -String observacao
        +clonar() CaracteristicasViolao
    }

    PrototypeVioloesApplication ..> FabricaPrototiposViolao
    FabricaPrototiposViolao o-- ViolaoPrototype
    ViolaoPrototype <|.. ViolaoBase
    ViolaoBase <|-- ViolaoSuperficial
    ViolaoBase <|-- ViolaoProfundo
    ViolaoBase o-- CaracteristicasViolao
```
