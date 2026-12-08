/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.2 — Por que isso é tão útil
 * No livro: arquivo Boleto.java
 */
package exemplo06;

public class Boleto extends Pagamento {

    @Override
    public double calcularTotal(double valor) {
        return valor + 3.50;   // tarifa de emissão
    }

    @Override
    public String descricao() {
        return "Boleto";
    }
}
