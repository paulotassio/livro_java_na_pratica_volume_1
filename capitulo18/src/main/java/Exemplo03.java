/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.2 — try e catch
 * Valores digitados no exemplo do livro: 3,5
 */
void main() {
    try {
        int n = Integer.parseInt(IO.readln("Quantidade: "));
        IO.println("Quantidade: " + n);
    } catch (NumberFormatException e) {
        IO.println("Erro: " + e.getMessage());
    }
}
