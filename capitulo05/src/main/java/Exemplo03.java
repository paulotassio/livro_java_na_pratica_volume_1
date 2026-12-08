/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.2 — O comando if-else
 * Valores digitados no exemplo do livro: 15
 */
void main() {
    int numero = Integer.parseInt(IO.readln("Digite um número inteiro: "));
    if (numero % 2 == 0) {
        IO.println(numero + " é par.");
    } else {
        IO.println(numero + " é ímpar.");
    }
}
