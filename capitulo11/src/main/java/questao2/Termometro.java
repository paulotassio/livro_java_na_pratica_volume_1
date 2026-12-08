/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 2
 * No livro: arquivo Termometro.java
 */
package questao2;

public class Termometro {
    private static final double ZERO_ABSOLUTO = -273.15;
    private double temperatura;

    public void aumentar(double graus) {
        temperatura += graus;
    }

    public void diminuir(double graus) {
        temperatura = Math.max(temperatura - graus, ZERO_ABSOLUTO);
    }

    public double getCelsius() {
        return temperatura;
    }

    public double getFahrenheit() {
        return temperatura * 9 / 5 + 32;
    }
}
