/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 1
 * No livro: arquivo Estagiario.java
 */
package questao1;

public class Estagiario extends Funcionario {
    private final double bolsa;

    public Estagiario(String nome, double bolsa) {
        super(nome);
        this.bolsa = bolsa;
    }

    @Override
    public double salarioFinal() {
        return bolsa;
    }
}
