# **Insertion Sort: análise de complexidade e refatoração**

Projeto prático da disciplina Complexidade de Algoritmos (Prof. Dr. Leonardo Angelo, UNIPÊ, 2026.2), Tema 3: Insertion Sort.

O código de partida (V0) foi refatorado 6 vezes. Cada versão reduz a quantidade de primitivas f(n) e dá a mesma saída que a V0.

Estrutura
src/
├── V0.java ... V6.java      as 7 versões do Insertion Sort
├── Ordenador.java           interface usada para percorrer as versões num laço
├── TesteEquivalencia.java   prova que todas as versões dão a mesma saída da V0
└── Experimento.java         mede o tempo e conta as primitivas de cada versão

Cada Vx.java tem dois métodos:

insercao(int[] v, int n): o algoritmo, usado na medição de tempo.
insercaoContando(int[] v, int n): a mesma lógica com o contador de primitivas (Vx.cont).
As versões
Versão	O que mudou
V0	código original do PDF (troca com aux)
V1	elemento inserido guardado em x; sai o aux
V2	desloca os maiores em vez de trocar; x escrito uma vez, fora do while
V3	índice j aponta para o vizinho da esquerda (menos aritmética por volta)
V4	sentinela: o menor vai para v[0] e o teste j >= 0 sai do while
V5	o for começa em i = 2
V6	busca binária da posição + deslocamento sem comparações
Requisitos
Java (JDK) 17 ou mais recente
Como compilar

Na pasta raiz do repositório:

javac -encoding UTF-8 -d out src/*.java

O -encoding UTF-8 evita problemas com os acentos.

Como rodar

Teste de equivalência: 1.000 vetores aleatórios mais 13 casos de borda, comparando cada versão com a V0.

java -cp out TesteEquivalencia

Experimento: tempo (mediana de 5 repetições) e primitivas para 8 tamanhos de n (1.000 a 20.000).

java -cp out Experimento > resultados.csv

A saída é em CSV (versao,n,tempo_ms,primitivas) e pode ser aberta numa planilha para gerar os gráficos. As linhas que começam com # são informações (máquina, caso medido, ganho total).

Resultados

Correção: as 7 versões (e os métodos com contador) passaram nos 1.013 testes de equivalência.

Primitivas e tempo (pior caso do PDF, vetor decrescente):

Versão	Primitivas (n = 1.000)	Tempo em ms (n = 20.000, mediana)
V0	8.000.993	101,54
V1	6.503.492	103,30
V2	5.006.990	52,68
V3	4.508.489	55,85
V4	3.499.517	59,47
V5	3.499.506	59,09
V6	3.073.740	12,92
Da V0 para a V6, as primitivas caíram 61,6% e o tempo ficou 7,86x menor.
Todas as versões continuam Θ(n²): as refatorações reduziram a constante, não a classe.
O tempo nem sempre acompanha as primitivas (por exemplo, V0 → V1 quase não mudou e V5 → V6 caiu 4,6x). O relatório discute essas diferenças entre teoria e medição.
