public class V6 {
    static void insercao(int[] v, int n) {
        if (n < 2) return;

        int m = 0;
        for (int k = 1; k < n; k++) {
            if (v[k] < v[m]) m = k;
        }
        int aux = v[0];
        v[0] = v[m];
        v[m] = aux;

        for (int i = 2; i < n; i++) {
            int x = v[i];

            int ini = 1;
            int fim = i;
            while (ini < fim) {
                int meio = ini + (fim - ini) / 2;
                if (v[meio] <= x) ini = meio + 1;
                else fim = meio;
            }


            for (int j = i; j > ini; j--) {
                v[j] = v[j - 1];
            }
            v[ini] = x;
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
        for (int i = 2; i < n; i++) {
            cont += 2;
            int x = v[i];

            cont += 1;
            int ini = 1;
            cont += 1;
            int fim = i;

            cont += 1;
            while (ini < fim) {
                cont += 4;
                int meio = ini + (fim - ini) / 2;
                cont += 2;
                if (v[meio] <= x) {
                    cont += 2;
                    ini = meio + 1;
                } else {
                    cont += 1;
                    fim = meio;
                }

                cont += 1;
            }

            cont += 1;
            cont += 1;
            for (int j = i; j > ini; j--) {
                cont += 4;
                v[j] = v[j - 1];
                cont += 1;
                cont += 1;
            }

            cont += 2;
            v[ini] = x;

            cont += 1;
            cont += 1;
        }
    }
}
