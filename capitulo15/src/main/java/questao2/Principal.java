/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Pagamento[] opcoes = { new Pix(), new ValePresente(500), new ValePresente(100) };
        double compra = 300.0;
        for (Pagamento p : opcoes) {
            p.pagar(compra);
        }
    }
}
