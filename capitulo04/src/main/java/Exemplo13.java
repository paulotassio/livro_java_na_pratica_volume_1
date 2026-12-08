/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.7 — Um programa sequencial completo
 * Valores digitados no exemplo do livro: Caneta | 3,50 | 12 | 10
 */
void main() {
    // Entrada
    String produto = IO.readln("Produto: ");
    double preco = Double.parseDouble(IO.readln("Preço unitário: ").replace(",", "."));
    int quantidade = Integer.parseInt(IO.readln("Quantidade: "));
    double descontoPercentual = Double.parseDouble(IO.readln("Desconto (%): ").replace(",", "."));

    // Processamento
    double subtotal = preco * quantidade;
    double desconto = subtotal * descontoPercentual / 100;
    double total = subtotal - desconto;

    // Saída
    IO.println("""

        ----- RESUMO DA COMPRA -----
        %d x %s
        Subtotal: R$ %10.2f
        Desconto: R$ %10.2f
        Total:    R$ %10.2f""".formatted(quantidade, produto, subtotal, desconto, total));
}
