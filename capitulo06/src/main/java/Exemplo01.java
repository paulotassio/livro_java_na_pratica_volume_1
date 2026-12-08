/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.1 — O laço while
 */
void main() {
    int contador = 1;
    while (contador <= 5) {
        IO.println("Repetição " + contador);
        contador++;
    }
    IO.println("Fim!");
}
