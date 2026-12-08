/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        IO.println(new Retangulo(3, 4));
        IO.println(new Retangulo(5));
        IO.println(new Retangulo("2,5 x 6"));
    }
}
