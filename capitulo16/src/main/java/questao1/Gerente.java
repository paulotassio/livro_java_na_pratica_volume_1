/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 1
 * No livro: arquivo Gerente.java
 */
package questao1;

public class Gerente extends Funcionario {
    private final double salarioBase;

    public Gerente(String nome, double salarioBase) {
        super(nome);
        this.salarioBase = salarioBase;
    }

    @Override
    public double salarioFinal() {
        return salarioBase * 1.20;
    }
}
