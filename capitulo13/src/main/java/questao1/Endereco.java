/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Gabarito — Questão 1
 * No livro: arquivo Endereco.java
 */
package questao1;

public record Endereco(String rua, int numero, String cidade, String uf) {

    public Endereco {
        uf = uf.toUpperCase();
        if (numero < 1) {
            numero = 0;
        }
    }

    public String formatado() {
        String num = numero == 0 ? "s/n" : String.valueOf(numero);
        return "%s, %s — %s/%s".formatted(rua, num, cidade, uf);
    }
}
