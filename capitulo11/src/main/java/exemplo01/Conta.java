/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.1 — O problema dos atributos expostos
 * No livro: arquivo Conta.java
 */
package exemplo01;

public class Conta {
    String titular;
    double saldo;

    boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }
}
