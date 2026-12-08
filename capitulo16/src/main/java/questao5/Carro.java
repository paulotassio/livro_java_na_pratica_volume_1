/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 5
 * No livro: arquivo Carro.java
 */
package questao5;

public record Carro(String placa, int eixos) implements Veiculo {
}
