/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.2 — Interfaces
 * No livro: arquivo Produto.java
 */
package exemplo02;

public class Produto implements Tributavel {
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularImposto() {
        return preco * 0.18;   // ICMS de 18%
    }

    @Override
    public String identificacao() {
        return "Produto: " + nome;
    }
}
