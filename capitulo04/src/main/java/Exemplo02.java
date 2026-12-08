/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.2 — Lendo dados com IO.readln
 * Valores digitados no exemplo do livro: 10 | 5
 */
void main() {
    int a = Integer.parseInt(IO.readln("Primeiro número: "));
    int b = Integer.parseInt(IO.readln("Segundo número: "));
    IO.println("Soma: " + (a + b));
}
