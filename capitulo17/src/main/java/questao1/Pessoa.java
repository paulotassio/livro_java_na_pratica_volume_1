/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 1
 * No livro: arquivo Pessoa.java
 */
package questao1;

public class Pessoa {
    private final String nome;
    private final Contato[] contatos = new Contato[5];
    private int quantidade = 0;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public boolean adicionarContato(String tipo, String valor) {
        if (quantidade == contatos.length) {
            return false;
        }
        contatos[quantidade] = new Contato(tipo, valor);
        quantidade++;
        return true;
    }

    public void listar() {
        IO.println(nome);
        for (int i = 0; i < quantidade; i++) {
            IO.println("  %-9s %s".formatted(contatos[i].tipo() + ":", contatos[i].valor()));
        }
    }
}
