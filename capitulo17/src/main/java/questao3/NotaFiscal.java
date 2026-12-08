/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 3
 * No livro: arquivo NotaFiscal.java
 */
package questao3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class NotaFiscal {
    private final int numero;
    private final LocalDate emissao;
    private final LinhaNota[] linhas = new LinhaNota[30];
    private int quantidade = 0;

    public NotaFiscal(int numero, LocalDate emissao) {
        this.numero = numero;
        this.emissao = emissao;
    }

    public void adicionarLinha(String descricao, int quantidade, double valor) {
        if (this.quantidade < linhas.length) {
            linhas[this.quantidade] = new LinhaNota(descricao, quantidade, valor);
            this.quantidade++;
        }
    }

    public double total() {
        double soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += linhas[i].total();
        }
        return soma;
    }

    public void imprimir() {
        IO.println("NOTA FISCAL Nº " + numero + " — emitida em "
                + emissao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        for (int i = 0; i < quantidade; i++) {
            LinhaNota l = linhas[i];
            IO.println("%-18s %3d x %7.2f = %8.2f".formatted(l.descricao(), l.quantidade(), l.valorUnitario(), l.total()));
        }
        IO.println("%-33s %8.2f".formatted("TOTAL", total()));
    }
}
