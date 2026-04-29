# Fábrica de Violões — Padrão Prototype

Aplicação Java demonstrando o **Padrão de Projeto Prototype** aplicado a uma fábrica de instrumentos musicais (violões).

## Tipos de Violão Disponíveis

| # | Tipo | Cordas | Material | Estilo | Nível |
|---|------|--------|----------|--------|-------|
| 1 | Clássico | 6 | Nylon | Acústico | Iniciante |
| 2 | Folk | 6 | Aço | Elétrico/Eletroacústico | Intermediário |
| 3 | Flet | 6 | Nylon | Elétrico | Profissional |
| 4 | Jumbo | 6 | Aço | Eletroacústico | Intermediário |
| 5 | 7 Cordas | 7 | Nylon | Acústico | Avançado |
| 6 | 12 Cordas | 12 | Aço | Acústico | Avançado |
| 7 | Zero (Parlor) | 6 | Nylon | Acústico | Casual |
| 8 | Duplo Zero (Parlor) | 6 | Nylon | Acústico | Intermediário |
| 9 | Triplo Zero (Parlor) | 6 | Nylon | Acústico | Intermediário |

## Estrutura do Projeto

```
violao-prototype/
├── pom.xml
├── compilar-e-executar.bat
└── src/main/java/
    ├── model/
    │   ├── Violao.java            ← Prototype (abstrato)
    │   ├── ViolaoClassico.java    ← Concrete Prototype
    │   ├── ViolaoFolk.java
    │   ├── ViolaoFlet.java
    │   ├── ViolaoJumbo.java
    │   ├── Violao7Cordas.java
    │   ├── Violao12Cordas.java
    │   ├── ViolaoZero.java
    │   ├── ViolaoDuploZero.java
    │   └── ViolaoTriploZero.java
    ├── factory/
    │   └── FabricaDeViolaos.java  ← Prototype Registry
    ├── MainRasa.java              ← Demo Clonagem Rasa
    └── MainProfunda.java          ← Demo Clonagem Profunda
```

## Como Executar

### Opção 1 — Script `.bat` (Windows, sem Maven)

```bat
compilar-e-executar.bat
```

### Opção 2 — Linha de Comando Manual

```bash
# Compilar
javac -d out -sourcepath src/main/java src/main/java/model/*.java src/main/java/factory/*.java src/main/java/Main*.java

# Clonagem Rasa
java -cp out MainRasa

# Clonagem Profunda
java -cp out MainProfunda
```

### Opção 3 — Maven

```bash
mvn compile

# Clonagem Rasa
mvn exec:java -Dexec.mainClass="MainRasa"

# Clonagem Profunda
mvn exec:java -Dexec.mainClass="MainProfunda"
```

## Diferença: Clonagem Rasa vs. Profunda

| Aspecto | Clonagem Rasa | Clonagem Profunda |
|---------|--------------|-------------------|
| Método | `super.clone()` | `super.clone()` + cópia manual da lista |
| Campos primitivos | Copiados independentemente | Copiados independentemente |
| Objetos mutáveis (List) | **Referência compartilhada** | **Nova lista independente** |
| Efeito colateral | Modificar clone altera o original | Modificar clone **não** afeta o original |

### Demonstração Visual

**Clonagem Rasa** — lista compartilhada:
```
original.caracteristicas ──┐
                            ├──► [ mesmo objeto na memória ]
clone.caracteristicas    ──┘
```

**Clonagem Profunda** — listas independentes:
```
original.caracteristicas ──► [ lista A ]
clone.caracteristicas    ──► [ lista B ]  ← cópia independente
```

## Padrão Prototype — Participantes

- **Prototype** → `Violao` (abstrato com `clonarRaso()` e `clonarProfundo()`)
- **Concrete Prototype** → `ViolaoClassico`, `ViolaoFolk`, `ViolaoFlet`, etc.
- **Prototype Registry** → `FabricaDeViolaos` (armazena e clona protótipos)
- **Client** → `MainRasa` e `MainProfunda`
