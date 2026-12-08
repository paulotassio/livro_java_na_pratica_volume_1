/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.2 — Por que isso é tão útil
 * No livro: arquivo Cartao.java
 */
package exemplo04;

public class Cartao extends Pagamento {
    private final int parcelas;

    public Cartao(int parcelas) {
        this.parcelas = parcelas;
    }

    public int getParcelas() {
        return parcelas;
    }

    @Override
    public double calcularTotal(double valor) {
        return parcelas > 1 ? valor * 1.04 : valor;   // 4% de juros se parcelado
    }

    @Override
    public String descricao() {
        return "Cartão em " + parcelas + "x";
    }
}
