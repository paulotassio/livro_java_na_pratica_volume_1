/*
 * Java na prática — Volume 1
 * Capítulo 11 — Encapsulamento e modificadores
 * Gabarito — Questão 5
 * No livro: arquivo Cofrinho.java
 */
package questao5;

public class Cofrinho {
    private int moedas5, moedas10, moedas25, moedas50, moedas100;

    public boolean depositar(int centavos) {
        switch (centavos) {
            case 5 -> moedas5++;
            case 10 -> moedas10++;
            case 25 -> moedas25++;
            case 50 -> moedas50++;
            case 100 -> moedas100++;
            default -> {
                return false;
            }
        }
        return true;
    }

    public double getTotal() {
        int centavos = moedas5 * 5 + moedas10 * 10 + moedas25 * 25 + moedas50 * 50 + moedas100 * 100;
        return centavos / 100.0;
    }

    public int getQuantidadeMoedas() {
        return moedas5 + moedas10 + moedas25 + moedas50 + moedas100;
    }
}
