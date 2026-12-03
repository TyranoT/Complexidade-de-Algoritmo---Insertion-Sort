public class V3 {
    static void insercao(int[] v, int n) {
        for (int i = 1; i < n; i++) {
            int x = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > x) {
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
        cont += 1;
        for (int i = 1; i < n; i++) {
            cont += 2;
            int x = v[i];
            cont += 2;
            int j = i - 1;

            cont += 4;
            while (j >= 0 && v[j] > x) {
                cont += 4;
                v[j + 1] = v[j];
                cont += 1;
                j--;

                cont += 4;
            }

            cont += 3;
            v[j + 1] = x;

            cont += 1;
            cont += 1;
        }
    }
}
