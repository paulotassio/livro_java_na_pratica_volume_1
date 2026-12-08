/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.6 — Listas de objetos e ordenação
 * No livro: arquivo Principal.java
 */
package exemplo07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Principal {

    void main() {
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("Mochila", 149.90, 8));
        produtos.add(new Produto("Caderno", 12.50, 40));
        produtos.add(new Produto("Estojo", 24.90, 0));
        produtos.add(new Produto("Caneta", 3.90, 200));

        Collections.sort(produtos);
        IO.println("Em ordem alfabética:");
        for (Produto p : produtos) {
            IO.println("  %-8s R$ %7.2f".formatted(p.nome(), p.preco()));
        }

        produtos.sort(Comparator.comparingDouble(Produto::preco).reversed());
        IO.println("Do mais caro ao mais barato: " + nomes(produtos));

        List<Produto> semEstoque = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.estoque() == 0) {
                semEstoque.add(p);
            }
        }
        IO.println("Sem estoque: " + nomes(semEstoque));
    }

    List<String> nomes(List<Produto> lista) {
        List<String> resultado = new ArrayList<>();
        for (Produto p : lista) {
            resultado.add(p.nome());
        }
        return resultado;
    }
}
