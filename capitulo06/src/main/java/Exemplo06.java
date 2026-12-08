/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.5 — O laço for
 */
void main() {
    IO.print("Contagem regressiva: ");
    for (int i = 10; i >= 1; i--) {
        IO.print(i + " ");
    }
    IO.println();

    IO.print("Pares até 20: ");
    for (int i = 0; i <= 20; i += 2) {
        IO.print(i + " ");
    }
    IO.println();
}
