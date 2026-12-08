/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 2
 * No livro: arquivo Desligavel.java
 */
package questao2;

public interface Desligavel {

    void ligar();

    void desligar();

    boolean estaLigado();

    default void alternar() {
        if (estaLigado()) {
            desligar();
        } else {
            ligar();
        }
    }
}
