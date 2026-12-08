/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.6 — Variáveis de objeto são referências
 * No livro: arquivo Principal.java
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
package exemplo04;

public class Principal {

    void main() {
        Produto p = null;
        IO.println(p.nome);
    }
}
