/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.5 — Enumerações com atributos e métodos
 * No livro: arquivo Tamanho.java
 */
package exemplo04;

public enum Tamanho {
    PEQUENO("P", 300, 4.50),
    MEDIO("M", 400, 6.00),
    GRANDE("G", 500, 7.50);

    private final String sigla;
    private final int mililitros;
    private final double preco;

    Tamanho(String sigla, int mililitros, double preco) {
        this.sigla = sigla;
        this.mililitros = mililitros;
        this.preco = preco;
    }

    public String getSigla() {
        return sigla;
    }

    public double getPreco() {
        return preco;
    }

    public String descricao() {
        return "%s (%d ml) — R$ %.2f".formatted(sigla, mililitros, preco);
    }

    public static Tamanho daSigla(String sigla) {
        for (Tamanho t : values()) {
            if (t.sigla.equalsIgnoreCase(sigla)) {
                return t;
            }
        }
        return null;
    }
}
