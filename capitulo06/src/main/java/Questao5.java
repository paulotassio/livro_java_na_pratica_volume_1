/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: 4
 */
void main() {
    int n = Integer.parseInt(IO.readln("Número de linhas: "));
    for (int linha = 1; linha <= n; linha++) {
        for (int i = 1; i <= linha; i++) {
            IO.print("*");
        }
        IO.println();
    }
}
