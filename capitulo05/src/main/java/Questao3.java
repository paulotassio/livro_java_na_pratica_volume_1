/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: 12 | 45 | 30
 */
void main() {
    int a = Integer.parseInt(IO.readln("Primeiro: "));
    int b = Integer.parseInt(IO.readln("Segundo: "));
    int c = Integer.parseInt(IO.readln("Terceiro: "));
    int maior = a;
    if (b > maior) {
        maior = b;
    }
    if (c > maior) {
        maior = c;
    }
    IO.println("Maior: " + maior);
}
