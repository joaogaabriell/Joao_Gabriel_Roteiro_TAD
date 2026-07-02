# Roteiro TAD — Tipos Abstratos de Dados

Atividade da disciplina de **Laboratório de Estrutura de Dados e Algoritmos (LEDA)**: implementação de Tipos Abstratos de Dados (TADs) do zero, em duas versões — com **array** e com **encadeamento**.

## Estruturas implementadas

| Estrutura | Versão com array | Versão encadeada |
|---|---|---|
| Pilha (LIFO) | `MinhaPilha` | `MinhaPilhaEncadeada` |
| Fila (FIFO) | `MinhaFila` (circular) | `MinhaFilaEncadeada` |
| Conjunto dinâmico | `MeuConjuntoDinamico` | `MeuConjuntoDinamicoEncadeado` |
| Lista encadeada | — | `ListaEncadeadaImpl` |
| Lista duplamente encadeada | — | `ListaDuplamenteEncadeadaImpl` |

Destaques da implementação:

- As versões com array crescem dinamicamente (redimensionamento com `Arrays.copyOf`).
- A fila com array usa **buffer circular** (índices `front`/`rear` com módulo).
- Operações em estruturas vazias (`pop`/`dequeue`) lançam exceção.

## Tecnologias

- Java
- Maven
- JUnit 5 (testes unitários)

## Como executar

```bash
mvn compile exec:java -Dexec.mainClass="org.TAD.Main"
```

Ou abra o projeto em uma IDE (IntelliJ, Eclipse) e execute a classe `Main`.

## Testes

```bash
mvn test
```

Cada estrutura tem sua própria classe de teste cobrindo inserção, remoção, busca e casos de borda.
