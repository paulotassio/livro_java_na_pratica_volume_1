/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Produto p = new Produto("Caneca", 10);
        int[] vendas = {4, 9, 6};
        for (int v : vendas) {
            try {
                p.vender(v);
                IO.println("Venda de " + v + " ok. Estoque: " + p.getEstoque());
            } catch (EstoqueInsuficienteException e) {
                IO.println(e.getMessage() + " Faltaram " + e.getFalta() + ".");
            }
        }
    }
}
