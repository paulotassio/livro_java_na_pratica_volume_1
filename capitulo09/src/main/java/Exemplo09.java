/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.5 — Vetores são referências
 */
void main() {
    int[] original = {1, 2, 3};
    int[] outro = original;
    outro[0] = 99;
    IO.println(Arrays.toString(original));

    int[] copia = Arrays.copyOf(original, original.length);
    copia[1] = 50;
    IO.println(Arrays.toString(original));
    IO.println(Arrays.toString(copia));
}
