/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 4
 * No livro: arquivo Item.java
 */
package questao4;

public record Item(String produto, double preco, int quantidade) {

    public double subtotal() {
        return preco * quantidade;
    }
}
