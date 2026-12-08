/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    void main() {
        Lampada sala = new Lampada();
        Lampada cozinha = sala;
        cozinha.ligar();
        IO.println(sala.estado());
        Lampada quarto = new Lampada();
        IO.println(quarto.estado());
        IO.println(sala == cozinha);
    }
}
