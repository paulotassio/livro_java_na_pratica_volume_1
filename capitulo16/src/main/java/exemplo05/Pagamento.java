/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.6 — Classes seladas
 * No livro: arquivo Pagamento.java
 */
package exemplo05;

public sealed interface Pagamento permits Pix, Cartao, Boleto {
}
