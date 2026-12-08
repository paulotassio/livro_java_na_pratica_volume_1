/*
 * Java na prática — Volume 1
 * Capítulo 6 — Estruturas de repetição
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: 34 | 15 | 61 | 18 | -1
 */
void main() {
    int quantidade = 0;
    int soma = 0;
    int maiores = 0;
    int idade = Integer.parseInt(IO.readln("Idade (negativo para encerrar): "));
    while (idade >= 0) {
        quantidade++;
        soma += idade;
        if (idade >= 18) {
            maiores++;
        }
        idade = Integer.parseInt(IO.readln("Idade (negativo para encerrar): "));
    }
    if (quantidade > 0) {
        IO.println("Pessoas: " + quantidade);
        IO.println("Média de idade: %.1f".formatted((double) soma / quantidade));
        IO.println("Maiores de idade: " + maiores);
    } else {
        IO.println("Nenhuma idade informada.");
    }
}
