/*
 * Java na prática — Volume 1
 * Capítulo 16 — Classes abstratas, interfaces e classes seladas
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

import java.util.Arrays;

public class Principal {

    void main() {
        Produto[] produtos = {
            new Produto("Café", 18.9),
            new Produto("Açúcar", 5.5),
            new Produto("Arroz", 27.9),
            new Produto("Sal", 5.5),
            new Produto("Feijão", 8.49)
        };
        Arrays.sort(produtos);
        for (Produto p : produtos) {
            IO.println(p);
        }
    }
}
