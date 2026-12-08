/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: x | 9
 */
void main() {
    int[] numeros = {10, 20, 30};
    while (true) {
        try {
            int i = Integer.parseInt(IO.readln("Índice: "));
            IO.println(numeros[i]);
            break;
        } catch (NumberFormatException e) {
            IO.println("Digite um número inteiro.");
        } catch (ArrayIndexOutOfBoundsException e) {
            IO.println("Índice inválido.");
            break;
        }
    }
}
