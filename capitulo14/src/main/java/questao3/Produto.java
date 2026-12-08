/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 3
 * No livro: arquivo Produto.java
 */
package questao3;

import java.util.Objects;

public class Produto {
    private final String codigo;
    private final String nome;
    private final double preco;

    public Produto(String codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Produto outro)) {
            return false;
        }
        return codigo.equals(outro.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return codigo + " — " + nome + " — R$ " + preco;
    }
}
