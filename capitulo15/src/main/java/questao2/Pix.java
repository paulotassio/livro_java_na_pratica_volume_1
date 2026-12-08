/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 2
 * No livro: arquivo Pix.java
 */
package questao2;

public class Pix extends Pagamento {

    @Override
    public double calcularTotal(double valor) {
        return valor * 0.95;
    }

    @Override
    public String descricao() {
        return "Pix (5% de desconto)";
    }
}
