/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.2 — Validação e métodos em records
 * No livro: arquivo Dinheiro.java
 */
package exemplo02;

public record Dinheiro(double valor, String moeda) {

    public Dinheiro {
        if (moeda == null || moeda.isBlank()) {
            moeda = "BRL";
        }
        moeda = moeda.toUpperCase();
        valor = Math.round(valor * 100) / 100.0;
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(valor + outro.valor, moeda);
    }

    public Dinheiro multiplicar(double fator) {
        return new Dinheiro(valor * fator, moeda);
    }

    public static Dinheiro reais(double valor) {
        return new Dinheiro(valor, "BRL");
    }
}
