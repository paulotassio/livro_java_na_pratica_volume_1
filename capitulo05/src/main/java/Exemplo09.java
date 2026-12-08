/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.6 — O operador ternário
 * Valores digitados no exemplo do livro: 17
 */
void main() {
    int idade = Integer.parseInt(IO.readln("Idade: "));
    String situacao = idade >= 18 ? "maior de idade" : "menor de idade";
    IO.println("Você é " + situacao + ".");
}
