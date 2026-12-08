/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 5
 * No livro: arquivo Biblioteca.java
 */
package questao5;

public class Biblioteca {
    private final Livro[] acervo = new Livro[100];
    private int quantidade = 0;

    public void adicionar(Livro livro) {
        if (quantidade < acervo.length) {
            acervo[quantidade++] = livro;
        }
    }

    public Livro buscar(String titulo) {
        for (int i = 0; i < quantidade; i++) {
            if (acervo[i].titulo().equalsIgnoreCase(titulo)) {
                return acervo[i];
            }
        }
        return null;
    }
}
