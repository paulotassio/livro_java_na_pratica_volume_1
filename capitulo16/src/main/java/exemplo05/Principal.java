/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.6 — Classes seladas
 * No livro: arquivo Principal.java
 */
package exemplo05;

import java.time.LocalDate;

public class Principal {

    double total(Pagamento p, double valor) {
        return switch (p) {
            case Pix pix -> valor * 0.95;
            case Cartao(String bandeira, int parcelas) when parcelas > 1 -> valor * 1.04;
            case Cartao c -> valor;
            case Boleto b -> valor + 3.50;
        };
    }

    String descricao(Pagamento p) {
        return switch (p) {
            case Pix(String chave) -> "Pix para a chave " + chave;
            case Cartao(String bandeira, int parcelas) -> bandeira + " em " + parcelas + "x";
            case Boleto(LocalDate vencimento) -> "Boleto com vencimento em " + vencimento;
        };
    }

    void main() {
        Pagamento[] opcoes = {
            new Pix("loja@exemplo.com"),
            new Cartao("Visa", 1),
            new Cartao("Elo", 6),
            new Boleto(LocalDate.of(2026, 12, 20))
        };
        for (Pagamento p : opcoes) {
            IO.println("%-42s R$ %7.2f".formatted(descricao(p), total(p, 300)));
        }
    }
}
