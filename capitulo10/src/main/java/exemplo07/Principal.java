/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.8 — Pacotes e importações
 * No livro: arquivo Principal.java
 */
package exemplo07;

import module java.base;

public class Principal {

    void main() {
        List<String> nomes = List.of("Ana", "Bruno");
        IO.println(nomes + " — " + LocalDate.of(2026, 1, 1).getDayOfWeek());
        IO.println(Arrays.toString(new int[3]));
    }
}
