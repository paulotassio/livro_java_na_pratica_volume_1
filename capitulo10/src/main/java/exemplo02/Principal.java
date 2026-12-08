/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.4 — Métodos: o comportamento dos objetos
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    void main() {
        Produto caderno = new Produto();
        caderno.nome = "Caderno";
        caderno.preco = 12.50;
        caderno.quantidade = 40;

        caderno.mostrar();
        caderno.darEntrada(10);
        caderno.mostrar();

        if (caderno.vender(15)) {
            IO.println("Venda de 15 cadernos realizada.");
        }
        if (!caderno.vender(100)) {
            IO.println("Estoque insuficiente para vender 100 cadernos.");
        }
        caderno.mostrar();
    }
}
