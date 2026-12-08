/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.1 — Associação: um objeto conhece outro
 * No livro: arquivo Principal.java
 */
package exemplo01;

public class Principal {

    void main() {
        Cliente ana = new Cliente("Ana Lima",
                new Endereco("Av. Nazaré", "1200", "Belém", "PA"));
        IO.println(ana.getNome() + " mora em " + ana.getEndereco().formatado());

        ana.mudarPara(new Endereco("Rua do Sol", "45", "Castanhal", "PA"));
        IO.println("Novo endereço: " + ana.getEndereco().formatado());
        IO.println("Cidade: " + ana.getEndereco().cidade());
    }
}
