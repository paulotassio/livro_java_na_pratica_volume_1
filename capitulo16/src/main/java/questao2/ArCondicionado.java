/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 2
 * No livro: arquivo ArCondicionado.java
 */
package questao2;

public class ArCondicionado implements Desligavel {
    private boolean ligado;
    private int temperatura = 23;

    @Override
    public void ligar() {
        ligado = true;
    }

    @Override
    public void desligar() {
        ligado = false;
    }

    @Override
    public boolean estaLigado() {
        return ligado;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public String toString() {
        return "Ar " + (ligado ? "ligado a " + temperatura + " °C" : "desligado");
    }
}
