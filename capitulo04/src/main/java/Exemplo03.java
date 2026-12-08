/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.2 — Lendo dados com IO.readln
 * Valores digitados no exemplo do livro: 1,75
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
void main() {
    double altura = Double.parseDouble(IO.readln("Altura: "));
    IO.println("Altura informada: " + altura);
}
