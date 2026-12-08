/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.6 — A classe Object
 * No livro: arquivo PessoaJuridica.java
 */
package exemplo05;

import java.util.Objects;

public class PessoaJuridica extends Pessoa {
    private final String cnpj;

    public PessoaJuridica(String razaoSocial, String cnpj) {
        super(razaoSocial);
        this.cnpj = cnpj.replaceAll("[^0-9]", "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PessoaJuridica outra)) {
            return false;
        }
        return cnpj.equals(outra.cnpj);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cnpj);
    }

    @Override
    public String toString() {
        return getNome() + " (CNPJ " + cnpj + ")";
    }
}
