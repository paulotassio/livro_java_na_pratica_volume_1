/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 2
 * No livro: arquivo Produto.java
 */
package questao2;

public class Produto {
    private final String nome;
    private int estoque;

    public Produto(String nome, int estoque) {
        this.nome = nome;
        this.estoque = estoque;
    }

    public void vender(int quantidade) throws EstoqueInsuficienteException {
        if (quantidade > estoque) {
            throw new EstoqueInsuficienteException(estoque, quantidade);
        }
        estoque -= quantidade;
    }

    public int getEstoque() {
        return estoque;
    }
}
