/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        Caixa[] caixas = {
            new Caixa(new DescontoPercentual(10)),
            new Caixa(new DescontoFixo(25)),
            new Caixa(new SemDesconto())
        };
        for (Caixa c : caixas) {
            IO.println("R$ %.2f".formatted(c.fecharVenda(180)));
        }
    }
}
