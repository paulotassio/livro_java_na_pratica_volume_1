/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 1
 * No livro: arquivo Principal.java
 */
package questao1;

public class Principal {

    void main() {
        Pessoa p = new Pessoa("Marta Ribeiro");
        p.adicionarContato("celular", "(91) 98888-0000");
        p.adicionarContato("e-mail", "marta@exemplo.com");
        p.adicionarContato("trabalho", "(91) 3222-1100");
        p.listar();
    }
}
