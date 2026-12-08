/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.2 — Por que isso é tão útil
 * No livro: arquivo Pix.java
 */
package exemplo06;

public class Pix extends Pagamento {

    @Override
    public double calcularTotal(double valor) {
        return valor * 0.95;   // 5% de desconto
    }

    @Override
    public String descricao() {
        return "Pix (5% de desconto)";
    }
}
