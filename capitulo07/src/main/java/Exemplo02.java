/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.2 — Parâmetros
 */
void mostrarLinha(char simbolo, int tamanho) {
    for (int i = 0; i < tamanho; i++) {
        IO.print(simbolo);
    }
    IO.println();
}

void main() {
    mostrarLinha('=', 20);
    mostrarLinha('*', 10);
    mostrarLinha('-', 30);
}
