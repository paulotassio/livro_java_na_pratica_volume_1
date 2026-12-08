/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.1 — Criando um vetor
 */
void main() {
    int[] quadrados = new int[5];
    for (int i = 0; i < quadrados.length; i++) {
        quadrados[i] = i * i;
    }
    IO.println(quadrados[3]);
    IO.println(Arrays.toString(quadrados));
}
