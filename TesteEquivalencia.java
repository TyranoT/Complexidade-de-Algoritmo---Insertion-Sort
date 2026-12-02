import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class TesteEquivalencia {

    static final int QTD_ALEATORIOS = 1000;
    static final int TAM_MAX = 100;     // tamanhos de 0 a 100
    static final int VALOR_MAX = 50;    // valores de -50 a 50 (faixa pequena -> muitos repetidos)

    public static void main(String[] args) {
        // V0 é o gabarito, então não entra na lista de versões testadas
        String[] nomes = { "V1", "V2", "V3", "V4", "V5", "V6" };
        Ordenador[] versoes = {
                V1::insercao, V2::insercao, V3::insercao,
                V4::insercao, V5::insercao, V6::insercao
        };

        // O insercaoContando de todas as versões (inclusive a V0) também tem que ordenar igual ao gabarito
        String[] nomesContando = { "V0 contando", "V1 contando", "V2 contando", "V3 contando",
                "V4 contando", "V5 contando", "V6 contando" };
        Ordenador[] contando = {
                V0::insercaoContando, V1::insercaoContando, V2::insercaoContando, V3::insercaoContando,
                V4::insercaoContando, V5::insercaoContando, V6::insercaoContando
        };

        List<int[]> entradas = new ArrayList<>();
        entradas.addAll(gerarAleatorios());
        entradas.addAll(casosDeBorda());

        // Gabaritos calculados uma vez só: gabaritos.get(t) é a resposta certa para entradas.get(t)
        List<int[]> gabaritos = new ArrayList<>();
        for (int[] entrada : entradas) {
            gabaritos.add(gerarGabarito(entrada));
        }

        // Confere se o próprio gabarito ordena certo (senão todas "passariam" junto com um V0 errado)
        for (int t = 0; t < entradas.size(); t++) {
            int[] esperado = entradas.get(t).clone();
            Arrays.sort(esperado);
            if (!Arrays.equals(gabaritos.get(t), esperado)) {
                System.out.println("V0 (gabarito): FALHOU em " + Arrays.toString(entradas.get(t)));
                return;
            }
        }
        System.out.println("V0 (gabarito): OK, confere com Arrays.sort (" + entradas.size() + " testes)");

        boolean tudoOk = true;
        for (int k = 0; k < versoes.length; k++) {
            boolean ok = testarVersao(nomes[k], versoes[k], entradas, gabaritos);
            if (!ok) tudoOk = false;
        }

        System.out.println();
        for (int k = 0; k < contando.length; k++) {
            boolean ok = testarVersao(nomesContando[k], contando[k], entradas, gabaritos);
            if (!ok) tudoOk = false;
        }

        System.out.println();
        System.out.println(tudoOk ? "Todas as versões (normais e contando) dão a mesma saída que a V0."
                : "Alguma versão falhou. Veja acima.");
    }

    // Roda uma versão em todas as entradas e compara com o gabarito.
    // Para no primeiro erro e mostra o vetor que falhou.
    static boolean testarVersao(String nome, Ordenador versao, List<int[]> entradas, List<int[]> gabaritos) {
        for (int t = 0; t < entradas.size(); t++) {
            int[] entrada = entradas.get(t);
            int[] gabarito = gabaritos.get(t);

            int[] resultado = entrada.clone();          // cópia nova: a entrada original nunca é alterada
            try {
                versao.ordenar(resultado, resultado.length);
            } catch (RuntimeException e) {              // ex.: índice -1 -> conta como falha, não derruba o teste
                System.out.println(nome + ": FALHOU em " + Arrays.toString(entrada));
                System.out.println("    exceção: " + e);
                return false;
            }

            if (!Arrays.equals(resultado, gabarito)) {
                System.out.println(nome + ": FALHOU em " + Arrays.toString(entrada));
                System.out.println("    esperado: " + Arrays.toString(gabarito));
                System.out.println("    obtido:   " + Arrays.toString(resultado));
                return false;
            }
        }
        System.out.println(nome + ": OK (" + entradas.size() + " testes)");
        return true;
    }

    static int[] gerarGabarito(int[] entrada) {
        int[] gabarito = entrada.clone();
        V0.insercao(gabarito, gabarito.length);
        return gabarito;
    }

    static List<int[]> gerarAleatorios() {
        Random rnd = new Random(42);
        List<int[]> lista = new ArrayList<>();
        for (int t = 0; t < QTD_ALEATORIOS; t++) {
            int n = rnd.nextInt(TAM_MAX + 1);                           // 0 a 100
            int[] v = new int[n];
            for (int i = 0; i < n; i++) {
                v[i] = rnd.nextInt(2 * VALOR_MAX + 1) - VALOR_MAX;      // -50 a 50
            }
            lista.add(v);
        }
        return lista;
    }

    static List<int[]> casosDeBorda() {
        List<int[]> lista = new ArrayList<>();
        lista.add(new int[] {});
        lista.add(new int[] { 7 });                       // 1 elemento
        lista.add(new int[] { 1, 2 });                    // 2 elementos, em ordem
        lista.add(new int[] { 2, 1 });                    // 2 elementos, invertidos
        lista.add(new int[] { 5, 5, 5, 5, 5 });           // todos iguais
        lista.add(new int[] { 1, 2, 3, 4, 5, 6 });        // já ordenado
        lista.add(new int[] { 6, 5, 4, 3, 2, 1 });        // ordem inversa
        lista.add(new int[] { -3, -9, -1, -7, -5 });      // só negativos
        lista.add(new int[] { 3, 1, 3, 2, 1, 3, 2 });     // com repetidos
        lista.add(new int[] { 1, 9, 8, 7, 6, 5 });        // menor já em v[0], resto decrescente (sentinela)
        lista.add(new int[] { 2, 4, 5, 1 });              // exemplo usado nas explicações
        lista.add(new int[] { 1, 5, 5 });                 // repetidos no fim (testa o <= da V6)
        lista.add(new int[] { Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1 }); // extremos do int
        return lista;
    }
}
