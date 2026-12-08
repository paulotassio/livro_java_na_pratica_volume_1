/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        Pedido a = new Pedido();
        Pedido b = new Pedido();
        Pedido c = new Pedido();
        a.registrar();
        b.registrar();
        c.registrar();
        IO.println(a.getCodigo() + " " + b.getCodigo() + " " + c.getCodigo());
        IO.println("Total registrado: " + Pedido.getTotalRegistrados());
    }
}
