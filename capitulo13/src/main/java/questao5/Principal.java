/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    void main() {
        Semaforo s = Semaforo.VERDE;
        for (int i = 0; i < 10; i++) {
            IO.print(s + " ");
            s = s.proximo();
        }
        IO.println();
    }
}
