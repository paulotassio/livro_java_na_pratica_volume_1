/*
 * Java na prática — Volume 1
 * Capítulo 15 — Polimorfismo e pattern matching
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void enviarTodas(Notificacao[] lista) {
        for (Notificacao n : lista) {
            n.enviar();
        }
    }

    void main() {
        enviarTodas(new Notificacao[]{
            new Email("ana@exemplo.com", "Seu boleto vence amanhã."),
            new Sms("(91) 98888-0000", "Código de acesso: 482913"),
            new Push("Bruno", "Seu pedido saiu para entrega.")
        });
    }
}
