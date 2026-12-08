/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 3
 * No livro: arquivo Retangulo.java
 */
package questao3;

public class Retangulo {
    private final double largura;
    private final double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public Retangulo(double lado) {
        this(lado, lado);
    }

    public Retangulo(String medidas) {
        String[] partes = medidas.toLowerCase().replace(" ", "").split("x");
        double l = Double.parseDouble(partes[0].replace(",", "."));
        double a = Double.parseDouble(partes[1].replace(",", "."));
        this(l, a);
    }

    @Override
    public String toString() {
        return largura + " x " + altura + " (área " + largura * altura + ")";
    }
}
