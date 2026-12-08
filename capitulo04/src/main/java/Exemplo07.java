/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.3 — Lendo dados com Scanner
 * Valores digitados no exemplo do livro: 30 | Maria Silva
 */
void main() {
    Scanner teclado = new Scanner(System.in);
    IO.print("Idade: ");
    int idade = teclado.nextInt();
    teclado.nextLine();   // descarta o Enter que sobrou
    IO.print("Nome completo: ");
    String nome = teclado.nextLine();
    IO.println("Nome: [" + nome + "], idade: " + idade);
}
