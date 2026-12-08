/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 3
 * No livro: arquivo Lampada.java
 */
package questao5;

public class Lampada {
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void alternar() {
        ligada = !ligada;
    }

    String estado() {
        return ligada ? "acesa" : "apagada";
    }
}
