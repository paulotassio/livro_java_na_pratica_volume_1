/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.2 — Atributos privados
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        Conta conta = new Conta();
        conta.definirTitular("Ana");
        conta.depositar(100);
        if (!conta.sacar(5000)) {
            IO.println("Saque recusado.");
        }
        conta.sacar(30);
        IO.println(conta.getTitular() + " — saldo: R$ " + conta.getSaldo());
    }
}
