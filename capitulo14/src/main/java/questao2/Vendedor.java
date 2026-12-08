/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 2
 * No livro: arquivo Vendedor.java
 */
package questao2;

public class Vendedor extends Funcionario {
    private final double totalVendido;

    public Vendedor(String nome, double salarioBase, double totalVendido) {
        super(nome, salarioBase);
        this.totalVendido = totalVendido;
    }

    @Override
    public double salarioFinal() {
        return getSalarioBase() + totalVendido * 0.05;
    }
}
