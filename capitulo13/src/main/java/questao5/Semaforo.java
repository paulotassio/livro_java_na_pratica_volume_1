/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 5
 * No livro: arquivo Semaforo.java
 */
package questao5;

public enum Semaforo {
    VERDE, AMARELO, VERMELHO;

    public Semaforo proximo() {
        return switch (this) {
            case VERDE -> AMARELO;
            case AMARELO -> VERMELHO;
            case VERMELHO -> VERDE;
        };
    }
}
