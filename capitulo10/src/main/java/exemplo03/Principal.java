/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.6 — Variáveis de objeto são referências
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        Produto a = new Produto();
        a.nome = "Caderno";

        Produto b = a;
        b.nome = "Agenda";
        IO.println(a.nome);

        Produto c = new Produto();
        c.nome = "Agenda";
        IO.println(a == b);
        IO.println(a == c);
    }
}
