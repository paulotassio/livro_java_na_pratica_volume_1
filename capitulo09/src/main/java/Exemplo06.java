/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.3 — Algoritmos básicos com vetores
 */
void main() {
    int[] vendas = {320, 450, 280, 610, 390, 505};

    int maior = vendas[0];
    int menor = vendas[0];
    int posicaoMaior = 0;
    for (int i = 1; i < vendas.length; i++) {
        if (vendas[i] > maior) {
            maior = vendas[i];
            posicaoMaior = i;
        }
        if (vendas[i] < menor) {
            menor = vendas[i];
        }
    }
    IO.println("Maior venda: " + maior + " (mês " + (posicaoMaior + 1) + ")");
    IO.println("Menor venda: " + menor);
}
