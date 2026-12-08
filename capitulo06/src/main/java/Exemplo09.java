/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.7 — Laços aninhados
 */
void main() {
    for (int linha = 1; linha <= 5; linha++) {
        for (int coluna = 1; coluna <= 5; coluna++) {
            IO.print("%4d".formatted(linha * coluna));
        }
        IO.println();
    }
}
