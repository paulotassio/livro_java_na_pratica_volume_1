/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.4 — Construtores flexíveis
 * No livro: arquivo Temperatura.java
 */
package exemplo05;

public class Temperatura {
    private final double celsius;

    public Temperatura(double celsius) {
        this.celsius = Math.max(celsius, -273.15);
    }

    public Temperatura(String texto) {
        String limpo = texto.strip().replace(",", ".").replace("°C", "");
        double valor = Double.parseDouble(limpo);
        this(valor);
    }

    public String toString() {
        return "%.1f °C".formatted(celsius);
    }
}
