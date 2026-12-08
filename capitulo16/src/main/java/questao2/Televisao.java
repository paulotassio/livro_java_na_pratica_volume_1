/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 2
 * No livro: arquivo Televisao.java
 */
package questao2;

public class Televisao implements Desligavel {
    private boolean ligada;

    @Override
    public void ligar() {
        ligada = true;
    }

    @Override
    public void desligar() {
        ligada = false;
    }

    @Override
    public boolean estaLigado() {
        return ligada;
    }

    @Override
    public String toString() {
        return "TV " + (ligada ? "ligada" : "desligada");
    }
}
