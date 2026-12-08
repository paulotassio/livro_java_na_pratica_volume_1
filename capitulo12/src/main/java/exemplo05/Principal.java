/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.4 — Construtores flexíveis
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() {
        IO.println(new Temperatura(31.5));
        IO.println(new Temperatura(" 28,7°C "));
        IO.println(new Temperatura(-500));
    }
}
