/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.5 — Condições compostas e decisões aninhadas
 * Valores digitados no exemplo do livro: 2500 | 1800
 */
void main() {
    double saldo = Double.parseDouble(IO.readln("Saldo: "));
    double saque = Double.parseDouble(IO.readln("Valor do saque: "));

    if (saque <= saldo) {
        saldo -= saque;
        IO.println("Saque realizado. Novo saldo: R$ %.2f".formatted(saldo));
        if (saldo < 1000) {
            IO.println("Atenção: seu saldo está abaixo de R$ 1.000,00.");
        }
    } else {
        IO.println("Saldo insuficiente.");
    }
}
