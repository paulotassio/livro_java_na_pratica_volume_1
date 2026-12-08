/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: vinte | 20 | 2006
 */
int lerInteiro(String mensagem) {
    while (true) {
        try {
            return Integer.parseInt(IO.readln(mensagem).strip());
        } catch (NumberFormatException e) {
            IO.println("Por favor, digite um número inteiro, sem letras nem vírgulas.");
        }
    }
}

void main() {
    int idade = lerInteiro("Idade: ");
    int ano = lerInteiro("Ano de nascimento: ");
    IO.println("Idade " + idade + ", nascido em " + ano + ".");
}
