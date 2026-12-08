/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.3 — A primeira classe
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Produto p1 = new Produto();
        p1.nome = "Caderno";
        p1.preco = 12.50;
        p1.quantidade = 40;

        Produto p2 = new Produto();
        p2.nome = "Caneta";
        p2.preco = 3.90;
        p2.quantidade = 200;

        IO.println(p1.nome + ": " + p1.quantidade + " unidades a R$ " + p1.preco);
        IO.println(p2.nome + ": " + p2.quantidade + " unidades a R$ " + p2.preco);
    }
}
