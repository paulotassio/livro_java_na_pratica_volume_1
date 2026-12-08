/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 4
 * No livro: arquivo DescontoPercentual.java
 */
package questao4;

public class DescontoPercentual implements Desconto {
    private final double percentual;

    public DescontoPercentual(double percentual) {
        this.percentual = percentual;
    }

    @Override
    public double aplicar(double valor) {
        return valor * (1 - percentual / 100);
    }
}
