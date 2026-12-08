/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 5
 * No livro: arquivo Cartao.java
 */
package questao5;

public class Cartao extends Pagamento {
    private final int parcelas;

    public Cartao(int parcelas) {
        this.parcelas = parcelas;
    }

    public int getParcelas() {
        return parcelas;
    }
}
