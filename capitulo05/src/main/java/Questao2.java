/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: 350
 */
void main() {
    double compra = Double.parseDouble(IO.readln("Valor da compra: ").replace(",", "."));
    double percentual;
    if (compra <= 100) {
        percentual = 0;
    } else if (compra <= 500) {
        percentual = 5;
    } else {
        percentual = 10;
    }
    double desconto = compra * percentual / 100;
    IO.println("Desconto: R$ %.2f".formatted(desconto));
    IO.println("Valor final: R$ %.2f".formatted(compra - desconto));
}
