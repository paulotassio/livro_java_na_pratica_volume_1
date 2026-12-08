/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 4
 * No livro: arquivo SemDesconto.java
 */
package questao4;

public class SemDesconto implements Desconto {

    @Override
    public double aplicar(double valor) {
        return valor;
    }
}
