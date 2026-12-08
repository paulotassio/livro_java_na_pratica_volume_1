/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: 2100
 */
void main() {
    int ano = Integer.parseInt(IO.readln("Ano: "));
    boolean bissexto = (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
    if (bissexto) {
        IO.println(ano + " é bissexto.");
    } else {
        IO.println(ano + " não é bissexto.");
    }
}
