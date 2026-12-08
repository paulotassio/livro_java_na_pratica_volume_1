/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.3 — Sobrecarga de construtores
 * No livro: arquivo Produto.java
 */
package exemplo04;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Produto(String nome, double preco) {
        this(nome, preco, 0);
    }

    public Produto(String nome) {
        this(nome, 0.0);
    }

    public String resumo() {
        return "%s: R$ %.2f (%d un.)".formatted(nome, preco, quantidade);
    }
}
