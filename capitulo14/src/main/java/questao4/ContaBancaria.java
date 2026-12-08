/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 4
 * No livro: arquivo ContaBancaria.java
 */
package questao4;

public class ContaBancaria {
    private final int numero;
    private final String titular;
    protected double saldo;

    public ContaBancaria(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }

    public String resumo() {
        return "Conta %d (%s): R$ %.2f".formatted(numero, titular, saldo);
    }
}
