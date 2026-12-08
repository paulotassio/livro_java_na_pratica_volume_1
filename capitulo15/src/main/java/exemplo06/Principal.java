/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Seção 15.4 — switch com padrões de tipo
 * No livro: arquivo Principal.java
 */
package exemplo06;

public class Principal {

    String recomendacao(Pagamento p) {
        return switch (p) {
            case Pix pix -> "Ótima escolha: o Pix tem desconto.";
            case Cartao c when c.getParcelas() > 1 -> "Atenção: " + c.getParcelas() + " parcelas com juros.";
            case Cartao c -> "Cartão à vista, sem juros.";
            case Boleto b -> "Pague o boleto até o vencimento.";
            default -> "Forma de pagamento sem recomendação.";
        };
    }

    void main() {
        Pagamento[] opcoes = { new Pix(), new Cartao(1), new Cartao(6), new Boleto(), new Pagamento() };
        for (Pagamento p : opcoes) {
            IO.println(p.descricao() + ": " + recomendacao(p));
        }
    }
}
