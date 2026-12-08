/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Gabarito — Questão 2
 * Valores digitados no exemplo do livro: 17 | 0
 */
void main() {
    try {
        int a = Integer.parseInt(IO.readln("Dividendo: "));
        int b = Integer.parseInt(IO.readln("Divisor: "));
        IO.println(a + " / " + b + " = " + a / b + ", resto " + a % b);
    } catch (NumberFormatException e) {
        IO.println("Digite apenas números inteiros.");
    } catch (ArithmeticException e) {
        IO.println("Não existe divisão por zero.");
    }
}
