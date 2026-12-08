/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.6 — Listas de objetos e ordenação
 * No livro: arquivo Produto.java
 */
package exemplo07;

public record Produto(String nome, double preco, int estoque) implements Comparable<Produto> {

    @Override
    public int compareTo(Produto outro) {
        return nome.compareTo(outro.nome);
    }
}
