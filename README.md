# Insertion Sort: análise de complexidade e refatoração

Projeto prático da disciplina **Complexidade de Algoritmos** — UNIPÊ, 2026.2 (Tema 3: Insertion Sort), ministrada pelo Prof. Dr. Leonardo Angelo.

O projeto parte de uma implementação original (V0) e apresenta seis refatorações. Cada versão mantém a saída da V0 e busca reduzir a quantidade de primitivas executadas.

## Estrutura do projeto

```text
src/
├── V0.java ... V6.java      Implementações do Insertion Sort
├── Ordenador.java           Interface para percorrer as versões
├── TesteEquivalencia.java   Testes de equivalência entre as versões
└── Experimento.java         Medição de tempo e contagem de primitivas
```

Cada classe `Vx.java` disponibiliza dois métodos:

- `insercao(int[] v, int n)`: executa o algoritmo e é usado na medição de tempo.
- `insercaoContando(int[] v, int n)`: executa a lógica com contagem de primitivas (`Vx.cont`).

## Evolução das versões

| Versão | Refatoração |
|:---:|---|
| V0 | Implementação original do PDF, baseada em trocas com `aux`. |
| V1 | Guarda o elemento a inserir em `x` e elimina o uso de `aux`. |
| V2 | Desloca os elementos maiores e grava `x` uma única vez, após o laço. |
| V3 | Faz `j` apontar para o vizinho à esquerda, reduzindo a aritmética por iteração. |
| V4 | Usa uma sentinela: coloca o menor elemento em `v[0]` e remove o teste `j >= 0` do laço. |
| V5 | Inicia o laço `for` em `i = 2`. |
| V6 | Usa busca binária para localizar a posição e desloca os elementos sem comparações adicionais. |

## Requisitos

- Java Development Kit (JDK) 17 ou superior.

## Compilação

Execute na raiz do repositório:

```bash
javac -encoding UTF-8 -d out src/*.java
```

A opção `-encoding UTF-8` evita problemas de codificação dos caracteres acentuados.

## Execução

### Testes de equivalência

Compara cada versão com a V0 em 1.000 vetores aleatórios e 13 casos de borda:

```bash
java -cp out TesteEquivalencia
```

### Experimento de desempenho

Mede o tempo (mediana de cinco repetições) e conta as primitivas para oito tamanhos de `n`, de 1.000 a 20.000:

```bash
java -cp out Experimento > resultados.csv
```

O arquivo gerado contém os campos `versao,n,tempo_ms,primitivas` e pode ser aberto em uma planilha para criar gráficos. Linhas iniciadas por `#` trazem informações sobre a máquina, o caso medido e o ganho total.

## Resultados

As sete versões e seus métodos de contagem passaram nos **1.013 testes de equivalência**.

A tabela apresenta as primitivas para `n = 1.000` e o tempo mediano, em milissegundos, para `n = 20.000`. O experimento usa o pior caso descrito no PDF: vetor em ordem decrescente.

| Versão | Primitivas (`n = 1.000`) | Tempo (ms, `n = 20.000`) |
|:---:|---:|---:|
| V0 | 8.000.993 | 101,54 |
| V1 | 6.503.492 | 103,30 |
| V2 | 5.006.990 | 52,68 |
| V3 | 4.508.489 | 55,85 |
| V4 | 3.499.517 | 59,47 |
| V5 | 3.499.506 | 59,09 |
| V6 | 3.073.740 | 12,92 |

Da V0 à V6, a contagem de primitivas diminuiu **61,6%**, e o tempo medido foi **7,86 vezes menor**.

Todas as versões permanecem em **Θ(n²)**. As refatorações reduzem a constante de custo, mas não alteram a classe de complexidade. A redução de primitivas nem sempre acompanha a redução do tempo: de V0 para V1, por exemplo, o tempo medido foi semelhante; de V5 para V6, caiu cerca de 4,6 vezes. O relatório discute essas diferenças entre a análise teórica e as medições.
