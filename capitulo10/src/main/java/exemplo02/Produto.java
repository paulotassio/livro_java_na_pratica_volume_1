/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.4 — Métodos: o comportamento dos objetos
 * No livro: arquivo Produto.java
 */
package exemplo02;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    double valorEmEstoque() {
        return preco * quantidade;
    }

    void darEntrada(int unidades) {
        quantidade += unidades;
    }

    boolean vender(int unidades) {
        if (unidades > quantidade) {
            return false;
        }
        quantidade -= unidades;
        return true;
    }

    void mostrar() {
        IO.println("%-10s %4d un.  R$ %7.2f  (estoque: R$ %.2f)"
                .formatted(nome, quantidade, preco, valorEmEstoque()));
    }
}
