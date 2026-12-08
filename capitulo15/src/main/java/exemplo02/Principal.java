/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.2 — Por que isso é tão útil
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    void main() {
        Pagamento[] opcoes = { new Pix(), new Cartao(1), new Cartao(6), new Boleto() };
        double compra = 300.0;
        IO.println("Opções para uma compra de R$ %.2f:".formatted(compra));
        for (Pagamento p : opcoes) {
            p.pagar(compra);
        }
    }
}
