/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 1
 * No livro: arquivo Retangulo.java
 */
package questao1;

public class Retangulo {
    private double largura = 1;
    private double altura = 1;

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura <= 0) {
            IO.println("Largura inválida: " + largura);
            return;
        }
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            IO.println("Altura inválida: " + altura);
            return;
        }
        this.altura = altura;
    }

    public double area() {
        return largura * altura;
    }
}
