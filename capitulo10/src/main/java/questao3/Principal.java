/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        Lampada l = new Lampada();
        IO.println("Inicial: " + l.estado());
        l.ligar();
        IO.println("Depois de ligar: " + l.estado());
        l.alternar();
        IO.println("Depois de alternar: " + l.estado());
        l.alternar();
        IO.println("Depois de alternar de novo: " + l.estado());
        l.desligar();
        IO.println("Depois de desligar: " + l.estado());
    }
}
