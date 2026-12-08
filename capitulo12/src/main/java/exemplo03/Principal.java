/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.2 — Validando no construtor
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        Conta a = new Conta("Ana Souza", 150);
        Conta b = new Conta("   ", -40);
        b.depositar(80);
        IO.println(a.resumo());
        IO.println(b.resumo());
    }
}
