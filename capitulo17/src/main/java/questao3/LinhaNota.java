/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 3
 * No livro: arquivo LinhaNota.java
 */
package questao3;

public record LinhaNota(String descricao, int quantidade, double valorUnitario) {

    public double total() {
        return quantidade * valorUnitario;
    }
}
