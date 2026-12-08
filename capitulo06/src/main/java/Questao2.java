/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: 25 | 15
 */
void main() {
    int n;
    do {
        n = Integer.parseInt(IO.readln("Número (0 a 20): "));
    } while (n < 0 || n > 20);

    long fatorial = 1;
    for (int i = 2; i <= n; i++) {
        fatorial *= i;
    }
    IO.println(n + "! = " + fatorial);
}
