/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: 245,80 | 4
 */
void main() {
    double conta = Double.parseDouble(IO.readln("Valor da conta: ").replace(",", "."));
    int pessoas = Integer.parseInt(IO.readln("Número de pessoas: "));
    double total = conta * 1.10;
    IO.println("Total com serviço: R$ %.2f".formatted(total));
    IO.println("Cada pessoa paga: R$ %.2f".formatted(total / pessoas));
}
