/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.2 — Lendo dados com IO.readln
 * Valores digitados no exemplo do livro: Fernanda
 */
void main() {
    String nome = IO.readln("Qual é o seu nome? ");
    IO.println("Seja bem-vinda, " + nome + "!");
}
