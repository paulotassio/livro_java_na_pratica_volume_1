/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.4 — Criando as suas próprias exceções
 * No livro: arquivo Conta.java
 */
package exemplo04;

public class Conta {
    private final String titular;
    private double saldo;

    public Conta(String titular) {
        this.titular = titular;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O depósito deve ser positivo.");
        }
        saldo += valor;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            throw new IllegalArgumentException("O saque deve ser positivo.");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }
        saldo -= valor;
    }

    public void transferir(double valor, Conta destino) throws SaldoInsuficienteException {
        sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public String toString() {
        return "%s: R$ %.2f".formatted(titular, saldo);
    }
}
