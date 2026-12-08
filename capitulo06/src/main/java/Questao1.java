/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Gabarito — Questão 1
 */
void main() {
    int soma = 0;
    for (int i = 1; i <= 100; i++) {
        soma += i;
    }
    IO.println("Soma: " + soma);
    IO.println("Média: " + soma / 100.0);
}
