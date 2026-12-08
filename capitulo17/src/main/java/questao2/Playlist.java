/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 2
 * No livro: arquivo Playlist.java
 */
package questao2;

public class Playlist {
    private final String nome;
    private final Musica[] musicas = new Musica[50];
    private int quantidade = 0;

    public Playlist(String nome) {
        this.nome = nome;
    }

    public boolean adicionar(Musica m) {
        if (quantidade == musicas.length) {
            return false;
        }
        musicas[quantidade++] = m;
        return true;
    }

    public String duracaoTotal() {
        int total = 0;
        for (int i = 0; i < quantidade; i++) {
            total += musicas[i].segundos();
        }
        return "%02d:%02d".formatted(total / 60, total % 60);
    }

    public void listar() {
        IO.println(nome + " (" + duracaoTotal() + ")");
        for (int i = 0; i < quantidade; i++) {
            IO.println("  " + musicas[i].titulo() + " — " + musicas[i].artista());
        }
    }
}
