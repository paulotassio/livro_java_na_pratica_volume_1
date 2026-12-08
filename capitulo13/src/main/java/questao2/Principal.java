/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Intervalo a = new Intervalo(10, 2);
        Intervalo b = new Intervalo(8, 15);
        Intervalo c = new Intervalo(20, 30);
        IO.println(a + " tamanho " + a.tamanho());
        IO.println("a contém 5? " + a.contem(5));
        IO.println("a sobrepõe b? " + a.sobrepoe(b));
        IO.println("a sobrepõe c? " + a.sobrepoe(c));
    }
}
