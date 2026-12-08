/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 1
 * No livro: arquivo Funcionario.java
 */
package questao1;

public abstract class Funcionario {
    private final String nome;

    protected Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double salarioFinal();
}
