/*
 * Java na prática — Volume 1
 * Capítulo 13 — Records e enumerações
 * Seção 13.2 — Validação e métodos em records
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    void main() {
        Dinheiro preco = Dinheiro.reais(19.999);
        Dinheiro frete = new Dinheiro(12.5, "brl");
        Dinheiro total = preco.multiplicar(3).somar(frete);
        IO.println(preco);
        IO.println(frete);
        IO.println(total);
    }
}
