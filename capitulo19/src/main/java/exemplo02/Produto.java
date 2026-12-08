/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.2 — Recusando valores inválidos
 * No livro: arquivo Produto.java
 */
package exemplo02;

import java.util.Objects;

public class Produto {
    private final String nome;
    private double preco;

    public Produto(String nome, double preco) {
        Objects.requireNonNull(nome, "O nome é obrigatório.");
        if (nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar em branco.");
        }
        this.nome = nome.strip();
        setPreco(preco);
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço inválido: " + preco);
        }
        this.preco = preco;
    }

    @Override
    public String toString() {
        return nome + " — R$ " + preco;
    }
}
