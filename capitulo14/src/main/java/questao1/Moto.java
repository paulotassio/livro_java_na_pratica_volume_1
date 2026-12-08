/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Gabarito — Questão 1
 * No livro: arquivo Moto.java
 */
package questao1;

public class Moto extends Veiculo {
    private final int cilindradas;

    public Moto(String placa, String modelo, int ano, int cilindradas) {
        super(placa, modelo, ano);
        this.cilindradas = cilindradas;
    }

    @Override
    public String descricao() {
        return super.descricao() + ", " + cilindradas + " cc";
    }
}
