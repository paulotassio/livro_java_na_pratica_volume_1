/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        IO.println(Estatistica.media(7, 8));
        IO.println(Estatistica.media(7, 8, 10));
        IO.println(Estatistica.media(new double[]{6.5, 7.0, 9.5, 8.0}));
    }
}
