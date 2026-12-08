/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.7 — Projeto final: agenda de contatos
 * No livro: arquivo ContatoDuplicadoException.java
 */
package exemplo08;

public class ContatoDuplicadoException extends Exception {

    public ContatoDuplicadoException(String nome) {
        super("Já existe um contato chamado " + nome + ".");
    }
}
