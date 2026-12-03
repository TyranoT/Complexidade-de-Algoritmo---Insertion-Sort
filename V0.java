public class V0 {
    static void insercao(int[] v, int n) {
        for (int i = 1; i < n; i++) {
            int j = i;
            while (j > 0 && v[j - 1] > v[j]) {
                int aux = v[j];
                v[j] = v[j - 1];
                v[j - 1] = aux;
                j--;
            }
        }
    }

    static long cont = 0;

    static void insercaoContando(int[] v, int n) {
        cont = 0;

        cont += 1;
        cont += 1;
        for (int i = 1; i < n; i++) {
            cont += 1;
            int j = i;

            cont += 6;
            while (j > 0 && v[j - 1] > v[j]) {
                cont += 2;
                int aux = v[j];
                cont += 4;
                v[j] = v[j - 1];
                cont += 3;
                v[j - 1] = aux;
                cont += 1;
                j--;

                cont += 6;
            }

            cont += 1;
            cont += 1;
        }
    }
}