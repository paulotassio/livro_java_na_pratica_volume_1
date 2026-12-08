/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.5 — Sobrescrita de métodos
 * No livro: arquivo RoboDomestico.java
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
package exemplo03;

public class RoboDomestico extends Robo {

    public RoboDomestico(String nome, String fabricante) {
        super(nome, fabricante);
    }

    @Override
    public void exibirInformacao() {
        IO.println("Robô doméstico");
    }
}
