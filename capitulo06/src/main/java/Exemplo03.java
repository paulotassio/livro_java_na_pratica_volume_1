/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.3 — Repetição até um valor de parada
 * Valores digitados no exemplo do livro: 35,50 | 12 | 8,90 | 0
 */
void main() {
    double total = 0;
    int itens = 0;
    double preco = Double.parseDouble(IO.readln("Preço do item (0 para encerrar): ").replace(",", "."));
    while (preco != 0) {
        total += preco;
        itens++;
        preco = Double.parseDouble(IO.readln("Preço do item (0 para encerrar): ").replace(",", "."));
    }
    IO.println("%d itens, total de R$ %.2f".formatted(itens, total));
}
