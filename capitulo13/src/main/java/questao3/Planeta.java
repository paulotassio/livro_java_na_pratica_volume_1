/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 3
 * No livro: arquivo Planeta.java
 */
package questao3;

public enum Planeta {
    MERCURIO("Mercúrio", 0.38), VENUS("Vênus", 0.91), TERRA("Terra", 1.0), MARTE("Marte", 0.38),
    JUPITER("Júpiter", 2.34), SATURNO("Saturno", 1.06), URANO("Urano", 0.92), NETUNO("Netuno", 1.19);

    private final String nome;
    private final double gravidadeRelativa;

    Planeta(String nome, double gravidadeRelativa) {
        this.nome = nome;
        this.gravidadeRelativa = gravidadeRelativa;
    }

    public String getNome() {
        return nome;
    }

    public double pesoEquivalente(double pesoNaTerra) {
        return pesoNaTerra * gravidadeRelativa;
    }
}
