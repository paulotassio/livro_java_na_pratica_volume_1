/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 1
 * No livro: arquivo Retangulo.java
 */
package questao1;

public class Retangulo {
    double largura;
    double altura;

    double area() {
        return largura * altura;
    }

    double perimetro() {
        return 2 * (largura + altura);
    }

    boolean ehQuadrado() {
        return largura == altura;
    }
}
