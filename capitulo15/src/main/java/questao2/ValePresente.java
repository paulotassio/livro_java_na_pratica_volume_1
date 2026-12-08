/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 2
 * No livro: arquivo ValePresente.java
 */
package questao2;

public class ValePresente extends Pagamento {
    private double saldo;

    public ValePresente(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String descricao() {
        return "Vale-presente";
    }

    @Override
    public void pagar(double valor) {
        if (valor > saldo) {
            IO.println("Saldo insuficiente no vale.");
            return;
        }
        saldo -= valor;
        super.pagar(valor);
    }
}
