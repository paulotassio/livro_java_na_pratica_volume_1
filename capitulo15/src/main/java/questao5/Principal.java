/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 5
 * No livro: arquivo Principal.java
 */
package questao5;

public class Principal {

    void main() {
        Pagamento[] lista = { new Cartao(2), new Pix(), new Cartao(5) };
        for (Pagamento p : lista) {
            if (p instanceof Cartao c) {
                IO.println("Cartão em " + c.getParcelas() + " parcelas");
            }
        }
    }
}
