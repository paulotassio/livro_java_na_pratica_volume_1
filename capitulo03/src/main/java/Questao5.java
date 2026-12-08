/*
 * Java na prática — Volume 1
 * Capítulo 3 — Tipos de dados, variáveis e operadores
 * Gabarito — Questão 5
 */
void main() {
    int quantidade = Integer.parseInt("12");
    double preco = Double.parseDouble("7.5");
    double desconto = Double.parseDouble("3");
    double total = quantidade * preco - desconto;
    IO.println("Total a pagar: R$ " + total);
}
