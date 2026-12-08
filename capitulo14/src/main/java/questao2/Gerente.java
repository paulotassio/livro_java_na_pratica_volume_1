/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 2
 * No livro: arquivo Gerente.java
 */
package questao2;

public class Gerente extends Funcionario {

    public Gerente(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    public double salarioFinal() {
        return getSalarioBase() * 1.20;
    }
}
