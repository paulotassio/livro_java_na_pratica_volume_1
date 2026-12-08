/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 2
 * No livro: arquivo EstoqueInsuficienteException.java
 */
package questao2;

public class EstoqueInsuficienteException extends Exception {
    private final int disponivel;
    private final int solicitado;

    public EstoqueInsuficienteException(int disponivel, int solicitado) {
        super("Estoque insuficiente: há " + disponivel + ", foram pedidas " + solicitado + ".");
        this.disponivel = disponivel;
        this.solicitado = solicitado;
    }

    public int getFalta() {
        return solicitado - disponivel;
    }
}
