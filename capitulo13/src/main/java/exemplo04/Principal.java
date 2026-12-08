/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.5 — Enumerações com atributos e métodos
 * No livro: arquivo Principal.java
 * Valores digitados no exemplo do livro: g | 2
 */
package exemplo04;

public class Principal {

    void main() {
        IO.println("Tamanhos disponíveis:");
        for (Tamanho t : Tamanho.values()) {
            IO.println("  " + t.descricao());
        }
        Tamanho escolhido = Tamanho.daSigla(IO.readln("Tamanho (P/M/G): "));
        if (escolhido == null) {
            IO.println("Tamanho inexistente.");
        } else {
            int quantidade = Integer.parseInt(IO.readln("Quantidade: "));
            IO.println("Total: R$ %.2f".formatted(escolhido.getPreco() * quantidade));
        }
    }
}
