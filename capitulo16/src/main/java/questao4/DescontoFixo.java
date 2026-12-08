/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 4
 * No livro: arquivo DescontoFixo.java
 */
package questao4;

public class DescontoFixo implements Desconto {
    private final double valorFixo;

    public DescontoFixo(double valorFixo) {
        this.valorFixo = valorFixo;
    }

    @Override
    public double aplicar(double valor) {
        return Math.max(valor - valorFixo, 0);
    }
}
