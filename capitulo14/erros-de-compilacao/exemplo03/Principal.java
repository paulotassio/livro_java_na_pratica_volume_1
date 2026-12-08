/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.5 — Sobrescrita de métodos
 * No livro: arquivo Principal.java
 */
package exemplo03;

public class Principal {

    void main() {
        Robo generico = new Robo("R-1", "Lar Robótica");
        RoboDomestico lumi = new RoboDomestico("Lumi", "Lar Robótica", "cozinhar");
        generico.exibirInformacoes();
        IO.println();
        lumi.exibirInformacoes();
    }
}
