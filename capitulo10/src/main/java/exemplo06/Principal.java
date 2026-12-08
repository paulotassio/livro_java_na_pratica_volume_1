/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.8 — Pacotes e importações
 * No livro: arquivo Principal.java
 */
package exemplo06;

import java.time.LocalDate;
import java.util.Arrays;

public class Principal {

    void main() {
        int[] numeros = {5, 3, 9, 1};
        Arrays.sort(numeros);
        IO.println(Arrays.toString(numeros));
        IO.println("Ano de " + LocalDate.of(2026, 12, 25) + ": " + LocalDate.of(2026, 12, 25).getYear());
    }
}
