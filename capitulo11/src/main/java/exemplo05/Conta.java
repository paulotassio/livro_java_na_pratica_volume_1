/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.5 — Membros estáticos
 * No livro: arquivo Conta.java
 */
package exemplo05;

public class Conta {
    private static int totalDeContas = 0;
    private static double taxaJurosMensal = 0.005;

    private int numero;
    private String titular;
    private double saldo;

    public void abrir(String titular) {
        totalDeContas++;
        this.numero = totalDeContas;
        this.titular = titular;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void renderJuros() {
        saldo += saldo * taxaJurosMensal;
    }

    public String resumo() {
        return "Conta %d (%s): R$ %.2f".formatted(numero, titular, saldo);
    }

    public static int getTotalDeContas() {
        return totalDeContas;
    }

    public static void setTaxaJurosMensal(double taxa) {
        taxaJurosMensal = taxa;
    }
}
