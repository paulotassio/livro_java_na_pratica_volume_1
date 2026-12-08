/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Gabarito — Questão 3
 * No livro: arquivo CpfInvalidoException.java
 */
package questao3;

public class CpfInvalidoException extends RuntimeException {

    public CpfInvalidoException(String mensagem) {
        super(mensagem);
    }
}
