/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.6 — A classe Object
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        Pessoa p = new Pessoa("Ana Lima", "ana@exemplo.com");
        IO.println(p);
        IO.println("Cliente: " + p);
    }
}
