/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.6 — Interrompendo laços: break e continue
 */
void main() {
    for (int i = 1; i <= 15; i++) {
        if (i % 3 == 0) {
            continue;
        }
        IO.print(i + " ");
    }
    IO.println();
}
