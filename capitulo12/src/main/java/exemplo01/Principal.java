/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.1 — O que é um construtor
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Produto caderno = new Produto("Caderno", 12.50);
        Produto caneta = new Produto("Caneta", 3.90);
        IO.println(caderno.getNome() + " — R$ " + caderno.getPreco());
        IO.println(caneta.getNome() + " — R$ " + caneta.getPreco());
    }
}
