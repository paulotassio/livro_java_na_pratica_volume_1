/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.3 — Conversões entre tipos: upcasting e downcasting
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        Pagamento p = new Cartao(3);
        if (p instanceof Cartao) {
            Cartao c = (Cartao) p;
            IO.println("Parcelas: " + c.getParcelas());
        }
    }
}
