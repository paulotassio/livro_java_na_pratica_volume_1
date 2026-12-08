/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 4
 * No livro: arquivo FormaPagamento.java
 */
package questao4;

public enum FormaPagamento {
    DINHEIRO(-5), PIX(-3), DEBITO(0), CREDITO(4);

    private final double percentual;

    FormaPagamento(double percentual) {
        this.percentual = percentual;
    }

    public double valorFinal(double valor) {
        return valor * (1 + percentual / 100);
    }
}
