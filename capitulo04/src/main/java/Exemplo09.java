/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.4 — Formatando a saída
 */
void main() {
    IO.println("%-10s|%8s".formatted("Produto", "Preço"));
    IO.println("%-10s|%8.2f".formatted("Arroz", 27.9));
    IO.println("%-10s|%8.2f".formatted("Café", 18.5));
    IO.println("%-10s|%8.2f".formatted("Azeite", 42.0));
    IO.println();
    IO.println("Total do ano: R$ %,.2f".formatted(1234567.891));
    IO.println("Pedido nº %05d".formatted(42));
}
