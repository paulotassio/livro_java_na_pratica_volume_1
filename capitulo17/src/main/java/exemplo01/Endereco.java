/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.1 — Associação: um objeto conhece outro
 * No livro: arquivo Endereco.java
 */
package exemplo01;

public record Endereco(String rua, String numero, String cidade, String uf) {

    public String formatado() {
        return "%s, %s — %s/%s".formatted(rua, numero, cidade, uf);
    }
}
