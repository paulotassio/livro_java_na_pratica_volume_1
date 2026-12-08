/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: 7
 */
void main() {
    String[] nomes = {"Ana", "Bruno", "Carla", "Davi", "Elaine"};
    int posicao = Integer.parseInt(IO.readln("Posição (0 a 4): "));

    // versão com exceção
    try {
        IO.println(nomes[posicao].toUpperCase());
    } catch (ArrayIndexOutOfBoundsException e) {
        IO.println("Posição inválida (com exceção).");
    }

    // versão com if
    if (posicao >= 0 && posicao < nomes.length) {
        IO.println(nomes[posicao].toUpperCase());
    } else {
        IO.println("Posição inválida (com if).");
    }
}
