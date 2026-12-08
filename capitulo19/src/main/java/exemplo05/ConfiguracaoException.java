/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.6 — Encadeando exceções
 * No livro: arquivo ConfiguracaoException.java
 */
package exemplo05;

public class ConfiguracaoException extends RuntimeException {

    public ConfiguracaoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
