/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.2 — Recusando valores inválidos
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    void main() {
        Produto p = new Produto("Caderno", 12.5);
        IO.println(p);
        try {
            p.setPreco(-3);
        } catch (IllegalArgumentException e) {
            IO.println("Erro: " + e.getMessage());
        }
        IO.println(p);

        try {
            Produto vazio = new Produto("  ", 10);
            IO.println(vazio);
        } catch (IllegalArgumentException e) {
            IO.println("Erro: " + e.getMessage());
        }
    }
}
