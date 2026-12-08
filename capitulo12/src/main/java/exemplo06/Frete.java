/*
 * Java na prática — Volume 1
 * Capítulo 12 — Construtores e sobrecarga
 * Seção 12.5 — Sobrecarga de métodos
 * No livro: arquivo Frete.java
 */
package exemplo06;

public class Frete {
    private static final double POR_KG = 4.50;
    private static final double TAXA_EXPRESSA = 15.0;

    public static double calcular(double pesoKg) {
        return pesoKg * POR_KG;
    }

    public static double calcular(double pesoKg, boolean expresso) {
        double valor = calcular(pesoKg);
        if (expresso) {
            valor += TAXA_EXPRESSA;
        }
        return valor;
    }

    public static double calcular(double pesoKg, boolean expresso, double desconto) {
        return calcular(pesoKg, expresso) * (1 - desconto / 100);
    }
}
