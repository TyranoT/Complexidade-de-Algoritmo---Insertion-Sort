public class V4 {
    static void insercao(int[] v, int n) {
        if (n < 2) return;

        int m = 0;
        for (int k = 1; k < n; k++) {
            if (v[k] < v[m]) m = k;
        }
        int aux = v[0];
        v[0] = v[m];
        v[m] = aux;

        for (int i = 1; i < n; i++) {
            int x = v[i];
            int j = i - 1;
            while (v[j] > x) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = x;
        }
    }

    static long cont = 0;

    static void insercaoContando(int[] v, int n) {
        cont = 0;

        cont += 1;
        if (n < 2) {
            cont += 1;
            return;
        }

        // sentinela
        cont += 1;
        int m = 0;
        cont += 1;
        cont += 1;
        for (int k = 1; k < n; k++) {
            cont += 3;
            if (v[k] < v[m]) {
                cont += 1;
                m = k;
            }
            cont += 1;
            cont += 1;
        }
        cont += 2;
        int aux = v[0];
        cont += 3;
        v[0] = v[m];
        cont += 2;
        v[m] = aux;

        cont += 1;
        cont += 1;
        for (int i = 1; i < n; i++) {
            cont += 2;
            int x = v[i];
            cont += 2;
            int j = i - 1;

            cont += 2;
            while (v[j] > x) {
                cont += 4;
                v[j + 1] = v[j];
                cont += 1;
                j--;

                cont += 2;
            }

            cont += 3;
            v[j + 1] = x;

            cont += 1;
            cont += 1;
        }
    }
}
