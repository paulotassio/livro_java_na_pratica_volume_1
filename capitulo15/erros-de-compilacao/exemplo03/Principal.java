/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.3 — Conversões entre tipos: upcasting e downcasting
 * No livro: arquivo Principal.java
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
package exemplo03;

public class Principal {

    void main() {
        Pagamento p = new Cartao(3);
        IO.println(p.getParcelas());
    }
}
