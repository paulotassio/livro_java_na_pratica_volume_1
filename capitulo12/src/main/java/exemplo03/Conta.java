/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.2 — Validando no construtor
 * No livro: arquivo Conta.java
 */
package exemplo03;

public class Conta {
    private static int ultimoNumero = 0;

    private final int numero;
    private final String titular;
    private double saldo;

    public Conta(String titular, double depositoInicial) {
        ultimoNumero++;
        this.numero = ultimoNumero;
        this.titular = (titular == null || titular.isBlank()) ? "(sem nome)" : titular.strip();
        this.saldo = Math.max(depositoInicial, 0);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public String resumo() {
        return "Conta %d — %s — R$ %.2f".formatted(numero, titular, saldo);
    }
}
