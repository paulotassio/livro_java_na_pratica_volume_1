/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.1 — Records: classes de dados em uma linha
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Ponto a = new Ponto(3, 4);
        Ponto b = new Ponto(3, 4);
        Ponto c = new Ponto(0, 0);

        IO.println(a);
        IO.println("x = " + a.x() + ", y = " + a.y());
        IO.println(a.equals(b));
        IO.println(a.equals(c));
        IO.println(a == b);
    }
}
