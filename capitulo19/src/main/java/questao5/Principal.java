/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

import java.time.LocalDate;

public class Principal {

    void main() {
        LocalDate hoje = LocalDate.of(2026, 12, 8);
        Agenda agenda = new Agenda();
        Compromisso[] lista = {
            new Compromisso(LocalDate.of(2026, 12, 10), "Dentista"),
            new Compromisso(LocalDate.of(2026, 11, 30), "Reunião antiga"),
            new Compromisso(LocalDate.of(2026, 12, 15), "Aula de Java"),
            new Compromisso(LocalDate.of(2026, 12, 20), "Confraternização"),
            new Compromisso(LocalDate.of(2026, 12, 24), "Ceia de Natal")
        };
        for (Compromisso c : lista) {
            try {
                agenda.adicionar(c, hoje);
                IO.println("Adicionado: " + c.descricao());
            } catch (IllegalArgumentException | IllegalStateException e) {
                IO.println("Recusado (" + c.descricao() + "): " + e.getMessage());
            }
        }
    }
}
