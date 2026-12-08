/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

import java.time.LocalDate;

public class Principal {

    void main() {
        NotaFiscal nf = new NotaFiscal(4521, LocalDate.of(2026, 12, 8));
        nf.adicionarLinha("Cabo HDMI", 2, 39.90);
        nf.adicionarLinha("Mouse sem fio", 1, 89.00);
        nf.adicionarLinha("Pilha AA (par)", 3, 12.50);
        nf.imprimir();
    }
}
