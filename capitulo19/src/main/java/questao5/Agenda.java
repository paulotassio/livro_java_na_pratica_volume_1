/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 5
 * No livro: arquivo Agenda.java
 */
package questao5;

import java.time.LocalDate;

public class Agenda {
    private final Compromisso[] compromissos = new Compromisso[3];
    private int quantidade = 0;

    public void adicionar(Compromisso c, LocalDate hoje) {
        if (quantidade == compromissos.length) {
            throw new IllegalStateException("A agenda está cheia.");
        }
        if (c.data().isBefore(hoje)) {
            throw new IllegalArgumentException("Data no passado: " + c.data());
        }
        compromissos[quantidade++] = c;
    }
}
