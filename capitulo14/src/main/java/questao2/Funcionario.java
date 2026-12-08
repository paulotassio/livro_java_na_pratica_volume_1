/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 2
 * No livro: arquivo Funcionario.java
 */
package questao2;

public class Funcionario {
    private final String nome;
    private final double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double salarioFinal() {
        return salarioBase;
    }
}
