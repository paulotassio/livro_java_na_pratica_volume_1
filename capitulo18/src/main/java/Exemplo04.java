/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.2 — try e catch
 * Valores digitados no exemplo do livro: abc | 12.5.3 | 4,75
 */
double lerDouble(String mensagem) {
    while (true) {
        String texto = IO.readln(mensagem);
        try {
            return Double.parseDouble(texto.strip().replace(",", "."));
        } catch (NumberFormatException e) {
            IO.println("\"" + texto + "\" não é um número válido. Tente de novo.");
        }
    }
}

void main() {
    double preco = lerDouble("Preço: ");
    IO.println("Preço com 10%% de desconto: R$ %.2f".formatted(preco * 0.9));
}
