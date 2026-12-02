import java.util.Arrays;
import java.util.Locale;

public class Experimento {

    static final int[] TAMANHOS = { 1000, 2000, 4000, 6000, 8000, 10000, 15000, 20000 };
    static final int REPETICOES = 5;
    static final int N_AQUECIMENTO = 2000;
    static final int RODADAS_AQUECIMENTO = 300;

    static final boolean MEDIR_PIOR_CASO_SENTINELA = true;

    static final String[] NOMES = { "V0", "V1", "V2", "V3", "V4", "V5", "V6" };
    static final Ordenador[] VERSOES = {
            V0::insercao, V1::insercao, V2::insercao, V3::insercao,
            V4::insercao, V5::insercao, V6::insercao
    };
    static final Ordenador[] CONTANDO = {
            V0::insercaoContando, V1::insercaoContando, V2::insercaoContando, V3::insercaoContando,
            V4::insercaoContando, V5::insercaoContando, V6::insercaoContando
    };

    static long soma = 0;

    public static void main(String[] args) {
        System.out.println("# java " + System.getProperty("java.version")
                + " | " + System.getProperty("os.name")
                + " | " + Runtime.getRuntime().availableProcessors() + " processadores");

        aquecer();

        // ----- pior caso do PDF: vetor decrescente -----
        double[][] tempos = medirTudo("decrescente", false);

        // ----- opcional: pior caso real das versões com sentinela -----
        if (MEDIR_PIOR_CASO_SENTINELA) {
            System.out.println();
            medirTudo("menor em v[0] + resto decrescente", true);
        }

        // ----- ganho total: V0 ÷ V6 no maior n (vetor decrescente) -----
        int ultimo = TAMANHOS.length - 1;
        double t0 = tempos[0][ultimo];
        double t6 = tempos[NOMES.length - 1][ultimo];
        System.out.println();
        System.out.println(String.format(Locale.US,
                "# ganho total (n = %d): V0 %.2f ms / V6 %.2f ms = %.2fx",
                TAMANHOS[ultimo], t0, t6, t0 / t6));

        System.out.println("# soma de controle: " + soma);
    }


    static double[][] medirTudo(String descricao, boolean menorNoInicio) {
        double[][] tempos = new double[VERSOES.length][TAMANHOS.length];

        System.out.println("# caso: " + descricao);
        System.out.println("versao,n,tempo_ms,primitivas");

        for (int t = 0; t < TAMANHOS.length; t++) {
            int n = TAMANHOS[t];
            int[] entrada = menorNoInicio ? gerarMenorNoInicio(n) : gerarDecrescente(n);

            for (int k = 0; k < VERSOES.length; k++) {
                double mediana = medirMediana(VERSOES[k], entrada);
                long primitivas = contar(k, entrada);
                tempos[k][t] = mediana;

                System.out.println(String.format(Locale.US, "%s,%d,%.2f,%d",
                        NOMES[k], n, mediana, primitivas));
            }
        }
        return tempos;
    }

    // Roda cada versão várias vezes, sem medir, para a JVM compilar o código antes das medições.
    static void aquecer() {
        int[] entrada = gerarDecrescente(N_AQUECIMENTO);
        for (int r = 0; r < RODADAS_AQUECIMENTO; r++) {
            for (int k = 0; k < VERSOES.length; k++) {
                int[] copia = entrada.clone();
                VERSOES[k].ordenar(copia, copia.length);
                soma += copia[0];

                copia = entrada.clone();
                CONTANDO[k].ordenar(copia, copia.length);
                soma += copia[0];
            }
        }
    }

    // Faz as repetições e devolve a mediana em ms.
    static double medirMediana(Ordenador versao, int[] entrada) {
        long[] tempos = new long[REPETICOES];

        for (int r = 0; r < REPETICOES; r++) {
            int[] copia = entrada.clone();              // cópia nova, fora do cronômetro

            long inicio = System.nanoTime();
            versao.ordenar(copia, copia.length);        // só a chamada fica dentro do cronômetro
            long fim = System.nanoTime();

            tempos[r] = fim - inicio;
            soma += copia[0];
        }

        Arrays.sort(tempos);
        return tempos[REPETICOES / 2] / 1_000_000.0;    // .0 para não perder as casas decimais
    }

    // Roda o insercaoContando da versão k uma vez e devolve o contador.
    static long contar(int k, int[] entrada) {
        int[] copia = entrada.clone();
        zerarContador(k);                               // garante que não sobra contagem de antes
        CONTANDO[k].ordenar(copia, copia.length);
        soma += copia[0];
        return lerContador(k);
    }

    // Cada versão tem o seu próprio cont, então o switch escolhe o certo.
    static long lerContador(int k) {
        switch (k) {
            case 0: return V0.cont;
            case 1: return V1.cont;
            case 2: return V2.cont;
            case 3: return V3.cont;
            case 4: return V4.cont;
            case 5: return V5.cont;
            case 6: return V6.cont;
            default: throw new IllegalArgumentException("versão inválida: " + k);
        }
    }

    static void zerarContador(int k) {
        switch (k) {
            case 0: V0.cont = 0; break;
            case 1: V1.cont = 0; break;
            case 2: V2.cont = 0; break;
            case 3: V3.cont = 0; break;
            case 4: V4.cont = 0; break;
            case 5: V5.cont = 0; break;
            case 6: V6.cont = 0; break;
            default: throw new IllegalArgumentException("versão inválida: " + k);
        }
    }

    // [n, n-1, ..., 1]
    static int[] gerarDecrescente(int n) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = n - i;
        }
        return v;
    }

    static int[] gerarMenorNoInicio(int n) {
        int[] v = new int[n];
        if (n == 0) return v;
        v[0] = 1;
        for (int i = 1; i < n; i++) {
            v[i] = n + 1 - i;
        }
        return v;
    }
}
