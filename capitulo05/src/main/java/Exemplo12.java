/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.7 — Escolhendo entre vários valores com switch
 * Valores digitados no exemplo do livro: 2
 */
void main() {
    int opcao = Integer.parseInt(IO.readln("Tamanho do café (1-P, 2-M, 3-G): "));
    double preco = switch (opcao) {
        case 1 -> 4.50;
        case 2 -> 6.00;
        case 3 -> 7.50;
        default -> 0.0;
    };
    IO.println("Preço: R$ %.2f".formatted(preco));
}
