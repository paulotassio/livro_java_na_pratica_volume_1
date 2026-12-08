/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 2
 * No livro: arquivo Horario.java
 */
package questao2;

public class Horario {
    private final int horas;
    private final int minutos;
    private final int segundos;

    public Horario(int h, int m, int s) {
        this.horas = Math.clamp(h, 0, 23);
        this.minutos = Math.clamp(m, 0, 59);
        this.segundos = Math.clamp(s, 0, 59);
    }

    public Horario(int h, int m) {
        this(h, m, 0);
    }

    public Horario(int totalSegundos) {
        this(totalSegundos / 3600, totalSegundos % 3600 / 60, totalSegundos % 60);
    }

    public String formatado() {
        return "%02d:%02d:%02d".formatted(horas, minutos, segundos);
    }
}
