/*
 * Java na prática — Volume 1
 * Capítulo 4 — Entrada e saída de dados
 * Seção 4.4 — Formatando a saída
 */
void main() {
    String produto = "Caderno";
    int quantidade = 3;
    double preco = 12.5;

    IO.println("%d x %s = R$ %.2f".formatted(quantidade, produto, quantidade * preco));
}
