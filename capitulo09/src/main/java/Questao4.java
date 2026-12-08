/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Gabarito — Questão 4
 */
void mostrar(int[][] m) {
    for (int[] linha : m) {
        for (int valor : linha) {
            IO.print("%4d".formatted(valor));
        }
        IO.println();
    }
}

void main() {
    int[][] m = new int[4][4];
    int valor = 1;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
            m[i][j] = valor;
            valor++;
        }
    }
    mostrar(m);

    int diagonal = 0;
    for (int i = 0; i < 4; i++) {
        diagonal += m[i][i];
    }
    IO.println("Soma da diagonal principal: " + diagonal);

    int[][] t = new int[4][4];
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
            t[j][i] = m[i][j];
        }
    }
    IO.println("Transposta:");
    mostrar(t);
}
