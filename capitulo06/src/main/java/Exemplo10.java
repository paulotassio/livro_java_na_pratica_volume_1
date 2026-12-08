/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Seção 6.8 — Exemplo completo: menu repetitivo
 * Valores digitados no exemplo do livro: 1 | 500 | 2 | 120 | 3 | 2 | 900 | 0
 */
void main() {
    double saldo = 0;
    int opcao;
    do {
        IO.print("""

            === CAIXA ELETRÔNICO ===
            1 - Depositar
            2 - Sacar
            3 - Ver saldo
            0 - Sair
            """);
        opcao = Integer.parseInt(IO.readln("Opção: "));
        switch (opcao) {
            case 1 -> {
                double valor = Double.parseDouble(IO.readln("Valor do depósito: ").replace(",", "."));
                saldo += valor;
                IO.println("Depósito realizado.");
            }
            case 2 -> {
                double valor = Double.parseDouble(IO.readln("Valor do saque: ").replace(",", "."));
                if (valor <= saldo) {
                    saldo -= valor;
                    IO.println("Saque realizado.");
                } else {
                    IO.println("Saldo insuficiente.");
                }
            }
            case 3 -> IO.println("Saldo: R$ %.2f".formatted(saldo));
            case 0 -> IO.println("Até logo!");
            default -> IO.println("Opção inválida.");
        }
    } while (opcao != 0);
}
