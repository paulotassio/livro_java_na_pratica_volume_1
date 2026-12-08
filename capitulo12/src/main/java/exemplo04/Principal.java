/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.3 — Sobrecarga de construtores
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        IO.println(new Produto("Caderno", 12.5, 40).resumo());
        IO.println(new Produto("Caneta", 3.9).resumo());
        IO.println(new Produto("Borracha").resumo());
    }
}
