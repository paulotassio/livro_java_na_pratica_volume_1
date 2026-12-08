/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.3 — Agregação e composição
 * No livro: arquivo ItemPedido.java
 */
package exemplo03;

public record ItemPedido(Produto produto, int quantidade) {

    public double subtotal() {
        return produto.preco() * quantidade;
    }
}
