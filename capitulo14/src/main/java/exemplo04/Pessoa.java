/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.6 — A classe Object
 * No livro: arquivo Pessoa.java
 */
package exemplo04;

public class Pessoa {
    private final String nome;
    private final String email;

    public Pessoa(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " <" + email + ">";
    }
}
