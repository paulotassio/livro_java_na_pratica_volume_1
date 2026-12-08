/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.2 — try e catch
 * Valores digitados no exemplo do livro: doze
 */
void main() {
    IO.println("Início");
    try {
        int n = Integer.parseInt(IO.readln("Digite um número: "));
        IO.println("O dobro é " + n * 2);
    } catch (NumberFormatException e) {
        IO.println("Isso não é um número inteiro.");
    }
    IO.println("Fim");
}
