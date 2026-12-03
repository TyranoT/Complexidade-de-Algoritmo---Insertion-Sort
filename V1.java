public class V1 {
    static void insercao(int[] v, int n) {
        for (int i = 1; i < n; i++) {
            int x = v[i];
            int j = i;
            while (j > 0 && v[j - 1] > x) {
                v[j] = v[j - 1];
                v[j - 1] = x;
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
            cont += 2;
            int x = v[i];
            cont += 1;
            int j = i;

            cont += 5;
            while (j > 0 && v[j - 1] > x) {
                cont += 4;
                v[j] = v[j - 1];
                cont += 3;
                v[j - 1] = x;
                cont += 1;
                j--;

                cont += 5;
            }

            cont += 1;
            cont += 1;
        }
    }
}
