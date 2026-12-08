/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.6 — Matrizes
 */
void main() {
    int[][] m = {
        {1, 2, 3},
        {4, 5, 6}
    };
    IO.println("Linhas: " + m.length);
    IO.println("Colunas: " + m[0].length);
    IO.println("Elemento da linha 1, coluna 2: " + m[1][2]);
    IO.println(Arrays.deepToString(m));
}
