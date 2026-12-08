/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 1
 * No livro: arquivo Retangulo.java
 */
package questao1;

public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        setLargura(largura);
        setAltura(altura);
    }

    public void setLargura(double largura) {
        if (largura <= 0) {
            throw new IllegalArgumentException("A largura deve ser maior que zero: " + largura);
        }
        this.largura = largura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero: " + altura);
        }
        this.altura = altura;
    }

    public double area() {
        return largura * altura;
    }
}
