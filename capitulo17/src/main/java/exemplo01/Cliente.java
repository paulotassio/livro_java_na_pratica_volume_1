/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.1 — Associação: um objeto conhece outro
 * No livro: arquivo Cliente.java
 */
package exemplo01;

public class Cliente {
    private final String nome;
    private Endereco endereco;

    public Cliente(String nome, Endereco endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void mudarPara(Endereco novo) {
        this.endereco = novo;
    }
}
