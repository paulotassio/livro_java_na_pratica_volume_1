/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.1 — O comando if
 * Valores digitados no exemplo do livro: 120
 */
void main() {
    double valorCompra = Double.parseDouble(IO.readln("Valor da compra: "));
    if (valorCompra >= 100) {
        IO.println("Você ganhou frete grátis!");
    }
    IO.println("Obrigado pela compra.");
}
