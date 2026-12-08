/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 4
 * No livro: arquivo CarrinhoDeCompras.java
 */
package questao4;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private final List<Item> itens = new ArrayList<>();

    public void adicionar(String produto, double preco, int quantidade) {
        for (int i = 0; i < itens.size(); i++) {
            Item atual = itens.get(i);
            if (atual.produto().equalsIgnoreCase(produto)) {
                itens.set(i, new Item(atual.produto(), atual.preco(), atual.quantidade() + quantidade));
                return;
            }
        }
        itens.add(new Item(produto, preco, quantidade));
    }

    public boolean remover(String produto) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).produto().equalsIgnoreCase(produto)) {
                itens.remove(i);
                return true;
            }
        }
        return false;
    }

    public double total() {
        double soma = 0;
        for (Item item : itens) {
            soma += item.subtotal();
        }
        return soma;
    }

    public void imprimir() {
        for (Item item : itens) {
            IO.println("%2d x %-12s R$ %7.2f".formatted(item.quantidade(), item.produto(), item.subtotal()));
        }
        IO.println("%-17s R$ %7.2f".formatted("TOTAL", total()));
    }
}
