/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: -8
 */
void main() {
    int n = Integer.parseInt(IO.readln("Número: "));
    if (n > 0) {
        IO.println("Positivo");
    } else if (n < 0) {
        IO.println("Negativo");
    } else {
        IO.println("Zero");
    }
}
