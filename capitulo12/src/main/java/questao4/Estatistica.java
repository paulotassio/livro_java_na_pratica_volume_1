/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Gabarito — Questão 4
 * No livro: arquivo Estatistica.java
 */
package questao4;

public class Estatistica {

    public static double media(int a, int b) {
        return (a + b) / 2.0;
    }

    public static double media(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static double media(double[] valores) {
        double soma = 0;
        for (double v : valores) {
            soma += v;
        }
        return valores.length == 0 ? 0 : soma / valores.length;
    }
}
