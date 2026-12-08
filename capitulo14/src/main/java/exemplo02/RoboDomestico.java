/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.5 — Sobrescrita de métodos
 * No livro: arquivo RoboDomestico.java
 */
package exemplo02;

public class RoboDomestico extends Robo {
    private final String tarefaPrincipal;

    public RoboDomestico(String nome, String fabricante, String tarefaPrincipal) {
        super(nome, fabricante);
        this.tarefaPrincipal = tarefaPrincipal;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        IO.println("Tarefa principal: " + tarefaPrincipal);
    }
}
