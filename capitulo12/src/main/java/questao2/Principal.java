/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        IO.println(new Horario(8, 5, 9).formatado());
        IO.println(new Horario(14, 75).formatado());
        IO.println(new Horario(3725).formatado());
    }
}
