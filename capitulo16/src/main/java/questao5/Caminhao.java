/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 5
 * No livro: arquivo Caminhao.java
 */
package questao5;

public record Caminhao(String placa, int eixos, double toneladas) implements Veiculo {
}
