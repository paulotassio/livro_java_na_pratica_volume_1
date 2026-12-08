/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Retangulo r = new Retangulo();
        r.setLargura(5);
        r.setAltura(-2);
        r.setAltura(3);
        IO.println(r.getLargura() + " x " + r.getAltura() + " = " + r.area());
    }
}
