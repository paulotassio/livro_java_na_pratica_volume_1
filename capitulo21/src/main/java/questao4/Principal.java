/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionar("Arroz 5 kg", 27.90, 1);
        carrinho.adicionar("Café", 18.50, 2);
        carrinho.adicionar("Leite", 5.49, 6);
        carrinho.adicionar("café", 18.50, 1);
        carrinho.remover("Leite");
        carrinho.imprimir();
    }
}
