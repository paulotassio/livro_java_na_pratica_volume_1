/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 2
 * No livro: arquivo Pagamento.java
 */
package questao2;

public class Pagamento {

    public double calcularTotal(double valor) {
        return valor;
    }

    public String descricao() {
        return "Pagamento";
    }

    public void pagar(double valor) {
        IO.println("%-22s R$ %8.2f".formatted(descricao(), calcularTotal(valor)));
    }
}
