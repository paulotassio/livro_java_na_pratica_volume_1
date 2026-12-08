/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 4
 * No livro: arquivo ContaEspecial.java
 */
package questao4;

public class ContaEspecial extends ContaBancaria {
    private final double limite;

    public ContaEspecial(int numero, String titular, double limite) {
        super(numero, titular);
        this.limite = limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo + limite) {
            return false;
        }
        saldo -= valor;
        return true;
    }
}
