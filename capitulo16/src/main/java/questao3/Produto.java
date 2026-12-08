/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 3
 * No livro: arquivo Produto.java
 */
package questao3;

public class Produto implements Comparable<Produto> {
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public int compareTo(Produto outro) {
        int porPreco = Double.compare(preco, outro.preco);
        if (porPreco != 0) {
            return porPreco;
        }
        return nome.compareTo(outro.nome);
    }

    @Override
    public String toString() {
        return nome + " R$ " + preco;
    }
}
