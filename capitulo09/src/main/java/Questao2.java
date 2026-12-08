/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Gabarito — Questão 2
 */
int contar(int[] v, int valor) {
    int quantidade = 0;
    for (int x : v) {
        if (x == valor) {
            quantidade++;
        }
    }
    return quantidade;
}

int[] semRepetidos(int[] v) {
    int[] resultado = new int[v.length];
    int usados = 0;
    for (int x : v) {
        boolean jaExiste = false;
        for (int i = 0; i < usados; i++) {
            if (resultado[i] == x) {
                jaExiste = true;
                break;
            }
        }
        if (!jaExiste) {
            resultado[usados] = x;
            usados++;
        }
    }
    return Arrays.copyOf(resultado, usados);
}

void main() {
    int[] v = {3, 1, 3, 2, 1, 3};
    IO.println("O 3 aparece " + contar(v, 3) + " vezes.");
    IO.println(Arrays.toString(semRepetidos(v)));
}
