/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.3 — Agregação e composição
 * No livro: arquivo Pedido.java
 */
package exemplo03;

public class Pedido {
    private static final int MAXIMO_DE_ITENS = 20;

    private final int numero;
    private final ItemPedido[] itens = new ItemPedido[MAXIMO_DE_ITENS];
    private int quantidadeDeItens = 0;

    public Pedido(int numero) {
        this.numero = numero;
    }

    public boolean adicionar(Produto produto, int quantidade) {
        if (quantidade <= 0 || quantidadeDeItens == MAXIMO_DE_ITENS) {
            return false;
        }
        itens[quantidadeDeItens] = new ItemPedido(produto, quantidade);
        quantidadeDeItens++;
        return true;
    }

    public double total() {
        double soma = 0;
        for (int i = 0; i < quantidadeDeItens; i++) {
            soma += itens[i].subtotal();
        }
        return soma;
    }

    public void imprimir() {
        IO.println("PEDIDO Nº " + numero);
        for (int i = 0; i < quantidadeDeItens; i++) {
            ItemPedido item = itens[i];
            IO.println("%3d x %-15s R$ %8.2f".formatted(
                    item.quantidade(), item.produto().nome(), item.subtotal()));
        }
        IO.println("%-21s R$ %8.2f".formatted("TOTAL", total()));
    }
}
