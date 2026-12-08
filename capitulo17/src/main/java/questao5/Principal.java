/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

import java.time.LocalDate;

public class Principal {

    void main() {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionar(new Livro("Dom Casmurro", "Machado de Assis"));
        biblioteca.adicionar(new Livro("Vidas Secas", "Graciliano Ramos"));

        Emprestimo e = new Emprestimo(biblioteca.buscar("vidas secas"), "Paulo", LocalDate.of(2026, 11, 10));
        LocalDate devolucao = LocalDate.of(2026, 12, 1);
        IO.println(e.resumo());
        IO.println("Dias de atraso: " + e.diasDeAtraso(devolucao));
        IO.println("Multa: R$ %.2f".formatted(e.multa(devolucao)));
    }
}
