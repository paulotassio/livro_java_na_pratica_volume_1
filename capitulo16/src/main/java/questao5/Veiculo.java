/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 5
 * No livro: arquivo Veiculo.java
 */
package questao5;

public sealed interface Veiculo permits Carro, Moto, Caminhao {
}
