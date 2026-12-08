/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 4
 * No livro: arquivo ContaCorrente.java
 */
package questao4;

public class ContaCorrente {
    String titular;
    double saldo;

    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }
}
