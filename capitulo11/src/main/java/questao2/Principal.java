/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Termometro t = new Termometro();
        t.aumentar(36.5);
        IO.println("%.2f °C = %.2f °F".formatted(t.getCelsius(), t.getFahrenheit()));
        t.diminuir(1000);
        IO.println("%.2f °C = %.2f °F".formatted(t.getCelsius(), t.getFahrenheit()));
    }
}
