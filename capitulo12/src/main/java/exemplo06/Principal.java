/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.5 — Sobrecarga de métodos
 * No livro: arquivo Principal.java
 */
package exemplo06;

public class Principal {

    void main() {
        IO.println("%.2f".formatted(Frete.calcular(3)));
        IO.println("%.2f".formatted(Frete.calcular(3, true)));
        IO.println("%.2f".formatted(Frete.calcular(3, true, 10)));
    }
}
