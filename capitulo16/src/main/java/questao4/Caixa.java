/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 4
 * No livro: arquivo Caixa.java
 */
package questao4;

public class Caixa {
    private final Desconto desconto;

    public Caixa(Desconto desconto) {
        this.desconto = desconto;
    }

    public double fecharVenda(double valor) {
        return desconto.aplicar(valor);
    }
}
