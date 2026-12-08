/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Exercícios práticos — enunciado da questão 5
 * Código do enunciado do exercício (para corrigir ou analisar).
 */
void main() {
    Scanner teclado = new Scanner(System.in);
    IO.print("Quantos anos você tem? ");
    int idade = teclado.nextInt();
    IO.print("Em que cidade você mora? ");
    String cidade = teclado.nextLine();
    IO.println("Você tem " + idade + " anos e mora em " + cidade + ".");
}
