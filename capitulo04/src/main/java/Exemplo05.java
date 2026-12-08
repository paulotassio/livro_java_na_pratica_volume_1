/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.3 — Lendo dados com Scanner
 * Valores digitados no exemplo do livro: 30 | 1,80
 */
void main() {
    Scanner teclado = new Scanner(System.in);

    IO.print("Idade: ");
    int idade = teclado.nextInt();
    IO.print("Altura: ");
    double altura = teclado.nextDouble();

    IO.println("Idade " + idade + ", altura " + altura);
}
