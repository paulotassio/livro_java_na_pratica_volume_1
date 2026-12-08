/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        ContaCorrente c = new ContaCorrente();
        c.titular = "Marta";
        c.depositar(300);
        IO.println("Depósito de 300 — saldo: " + c.saldo);
        c.depositar(-50);
        IO.println("Depósito de -50 (ignorado) — saldo: " + c.saldo);
        IO.println("Saque de 120: " + (c.sacar(120) ? "ok" : "recusado") + " — saldo: " + c.saldo);
        IO.println("Saque de 500: " + (c.sacar(500) ? "ok" : "recusado") + " — saldo: " + c.saldo);
    }
}
