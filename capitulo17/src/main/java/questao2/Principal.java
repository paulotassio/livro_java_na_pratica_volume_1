/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 2
 * No livro: arquivo Principal.java
 */
package questao2;

public class Principal {

    void main() {
        Musica m1 = new Musica("Asa Branca", "Luiz Gonzaga", 186);
        Musica m2 = new Musica("Garota de Ipanema", "Tom Jobim", 324);
        Musica m3 = new Musica("Chuva de Prata", "Gal Costa", 239);

        Playlist viagem = new Playlist("Viagem");
        viagem.adicionar(m1);
        viagem.adicionar(m2);
        Playlist favoritas = new Playlist("Favoritas");
        favoritas.adicionar(m2);
        favoritas.adicionar(m3);

        viagem.listar();
        favoritas.listar();
    }
}
