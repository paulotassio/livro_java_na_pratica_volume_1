/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.3 — Agregação e composição
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        Produto caderno = new Produto("P01", "Caderno", 12.50);
        Produto caneta = new Produto("P02", "Caneta azul", 3.90);
        Produto mochila = new Produto("P03", "Mochila", 149.90);

        Pedido pedido = new Pedido(1001);
        pedido.adicionar(caderno, 4);
        pedido.adicionar(caneta, 10);
        pedido.adicionar(mochila, 1);
        pedido.imprimir();
    }
}
