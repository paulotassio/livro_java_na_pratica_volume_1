/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 4
 * No livro: arquivo Principal.java
 */
package questao4;

public class Principal {

    void main() {
        for (FormaPagamento f : FormaPagamento.values()) {
            IO.println("%-9s R$ %.2f".formatted(f, f.valorFinal(200)));
        }
    }
}
