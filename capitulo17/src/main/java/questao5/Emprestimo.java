/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 5
 * No livro: arquivo Emprestimo.java
 */
package questao5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private static final double MULTA_POR_DIA = 1.50;

    private final Livro livro;
    private final String leitor;
    private final LocalDate dataEmprestimo;
    private final LocalDate devolucaoPrevista;

    public Emprestimo(Livro livro, String leitor, LocalDate dataEmprestimo) {
        this.livro = livro;
        this.leitor = leitor;
        this.dataEmprestimo = dataEmprestimo;
        this.devolucaoPrevista = dataEmprestimo.plusDays(14);
    }

    public long diasDeAtraso(LocalDate hoje) {
        long dias = ChronoUnit.DAYS.between(devolucaoPrevista, hoje);
        return Math.max(dias, 0);
    }

    public double multa(LocalDate hoje) {
        return diasDeAtraso(hoje) * MULTA_POR_DIA;
    }

    public String resumo() {
        return "\"" + livro.titulo() + "\" emprestado a " + leitor
                + " em " + dataEmprestimo + ", devolução prevista em " + devolucaoPrevista;
    }
}
