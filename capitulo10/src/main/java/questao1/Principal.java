/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Retangulo r1 = new Retangulo();
        r1.largura = 3;
        r1.altura = 5;
        Retangulo r2 = new Retangulo();
        r2.largura = 4;
        r2.altura = 4;

        IO.println("r1: área " + r1.area() + ", perímetro " + r1.perimetro() + ", quadrado? " + r1.ehQuadrado());
        IO.println("r2: área " + r2.area() + ", perímetro " + r2.perimetro() + ", quadrado? " + r2.ehQuadrado());
    }
}
