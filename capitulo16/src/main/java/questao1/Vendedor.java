/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 1
 * No livro: arquivo Vendedor.java
 */
package questao1;

public class Vendedor extends Funcionario {
    private final double salarioBase;
    private final double totalVendido;

    public Vendedor(String nome, double salarioBase, double totalVendido) {
        super(nome);
        this.salarioBase = salarioBase;
        this.totalVendido = totalVendido;
    }

    @Override
    public double salarioFinal() {
        return salarioBase + totalVendido * 0.05;
    }
}
