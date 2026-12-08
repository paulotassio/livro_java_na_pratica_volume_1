/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 3
 * No livro: arquivo Notificacao.java
 */
package questao3;

public class Notificacao {
    private final String destinatario;
    private final String mensagem;

    public Notificacao(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void enviar() {
        IO.println("Notificação para " + destinatario + ": " + mensagem);
    }
}
