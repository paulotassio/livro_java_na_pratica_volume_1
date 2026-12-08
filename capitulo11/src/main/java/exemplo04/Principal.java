/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Seção 11.3 — Getters e setters
 * No livro: arquivo Principal.java
 */
package exemplo04;

public class Principal {

    void main() {
        Produto p = new Produto();
        p.setNome("  Caderno  ");
        p.setPreco(12.5);
        p.setPreco(-3);
        p.setNome("   ");
        p.darEntrada(40);
        p.vender(5);
        IO.println("[" + p.getNome() + "] R$ " + p.getPreco() + " — " + p.getQuantidade() + " un.");
    }
}
