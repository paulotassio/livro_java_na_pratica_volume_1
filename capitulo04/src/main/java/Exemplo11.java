/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.5 — Textos de várias linhas: blocos de texto
 */
void main() {
    String cliente = "Paulo";
    double total = 159.9;
    String recibo = """
        Cliente: %s
        Total:   R$ %.2f
        Obrigado pela preferência!
        """.formatted(cliente, total);
    IO.print(recibo);
}
