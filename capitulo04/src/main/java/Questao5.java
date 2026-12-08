/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: 34 | Santarém
 */
void main() {
    Scanner teclado = new Scanner(System.in);
    IO.print("Quantos anos você tem? ");
    int idade = teclado.nextInt();
    teclado.nextLine();   // descarta o Enter
    IO.print("Em que cidade você mora? ");
    String cidade = teclado.nextLine();
    IO.println("Você tem " + idade + " anos e mora em " + cidade + ".");
}
