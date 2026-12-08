/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.6 — A classe Object
 * No livro: arquivo PessoaFisica.java
 */
package exemplo05;

import java.util.Objects;

public class PessoaFisica extends Pessoa {
    private final String cpf;

    public PessoaFisica(String nome, String cpf) {
        super(nome);
        this.cpf = cpf.replaceAll("[^0-9]", "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PessoaFisica outra)) {
            return false;
        }
        return cpf.equals(outra.cpf);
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
