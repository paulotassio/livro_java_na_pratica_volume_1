/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Seção 16.6 — Classes seladas
 * No livro: arquivo Boleto.java
 */
package exemplo05;

import java.time.LocalDate;

public record Boleto(LocalDate vencimento) implements Pagamento {
}
