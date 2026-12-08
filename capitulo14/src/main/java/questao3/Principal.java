/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        Produto a = new Produto("P10", "Café 500 g", 18.90);
        Produto b = new Produto("P10", "Café 500 g", 21.50);
        IO.println(a);
        IO.println(b);
        IO.println("Iguais? " + a.equals(b));
    }
}
