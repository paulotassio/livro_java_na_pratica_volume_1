/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: Ana | 2001
 */
void main() {
    final int ANO_ATUAL = 2026;
    String nome = IO.readln("Nome: ");
    int anoNascimento = Integer.parseInt(IO.readln("Ano de nascimento: "));
    int idade = ANO_ATUAL - anoNascimento;
    IO.println("Olá, %s! Em %d você completa %d anos.".formatted(nome, ANO_ATUAL, idade));
}
