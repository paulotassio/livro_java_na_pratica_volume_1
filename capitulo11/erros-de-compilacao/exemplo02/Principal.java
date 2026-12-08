/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.2 — Atributos privados
 * No livro: arquivo Principal.java
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
package exemplo02;

public class Principal {

    void main() {
        Conta conta = new Conta();
        conta.saldo = 1000000;
    }
}
