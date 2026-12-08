/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.4 — Criando as suas próprias exceções
 * No livro: arquivo SaldoInsuficienteException.java
 */
package exemplo04;

public class SaldoInsuficienteException extends Exception {
    private final double saldo;
    private final double valorSolicitado;

    public SaldoInsuficienteException(double saldo, double valorSolicitado) {
        super("Saldo insuficiente: saldo R$ %.2f, saque de R$ %.2f".formatted(saldo, valorSolicitado));
        this.saldo = saldo;
        this.valorSolicitado = valorSolicitado;
    }

    public double getFalta() {
        return valorSolicitado - saldo;
    }
}
