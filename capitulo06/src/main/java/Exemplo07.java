/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.6 — Interrompendo laços: break e continue
 */
void main() {
    int numero = 100;
    while (true) {
        if (numero % 7 == 0 && numero % 9 == 0) {
            break;
        }
        numero++;
    }
    IO.println("Encontrado: " + numero);
}
