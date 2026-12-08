/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: 50 | 30 | 42
 */
void main() {
    final int SECRETO = 42;
    int tentativas = 0;
    int palpite;
    do {
        palpite = Integer.parseInt(IO.readln("Seu palpite: "));
        tentativas++;
        if (palpite < SECRETO) {
            IO.println("Maior!");
        } else if (palpite > SECRETO) {
            IO.println("Menor!");
        }
    } while (palpite != SECRETO);
    IO.println("Acertou em " + tentativas + " tentativas!");
}
