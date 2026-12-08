/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.5 — Sobrescrita de métodos
 * No livro: arquivo Robo.java
 */
package exemplo02;

public class Robo {
    private final String nome;
    private final String fabricante;

    public Robo(String nome, String fabricante) {
        this.nome = nome;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return nome;
    }

    public void exibirInformacoes() {
        IO.println("Nome: " + nome);
        IO.println("Fabricante: " + fabricante);
    }
}
