/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.1 — O problema dos atributos expostos
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Conta conta = new Conta();
        conta.titular = "Ana";
        conta.saldo = 100;

        conta.saldo = conta.saldo - 5000;   // ninguém impede!
        IO.println("Saldo: " + conta.saldo);
    }
}
