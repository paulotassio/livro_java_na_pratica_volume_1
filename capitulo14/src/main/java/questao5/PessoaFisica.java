/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 5
 * No livro: arquivo PessoaFisica.java
 */
package questao5;

import java.util.Objects;

public class PessoaFisica extends Pessoa {
    private final String cpf;

    public PessoaFisica(String nome, String cpf) {
        super(nome);
        this.cpf = cpf.replaceAll("[^0-9]", "");
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PessoaFisica outra && cpf.equals(outra.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        return getNome() + " (CPF " + cpf + ")";
    }
}
