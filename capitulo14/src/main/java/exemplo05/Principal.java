/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.6 — A classe Object
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() {
        PessoaFisica a = new PessoaFisica("Ana Lima", "529.982.247-25");
        PessoaFisica b = new PessoaFisica("Ana L. Lima", "52998224725");
        PessoaJuridica loja = new PessoaJuridica("Loja Boa Vista Ltda.", "12.345.678/0001-90");

        IO.println(a);
        IO.println(b);
        IO.println(loja);
        IO.println("a == b: " + (a == b));
        IO.println("a.equals(b): " + a.equals(b));
        IO.println("a.equals(loja): " + a.equals(loja));
        IO.println("hashCode igual: " + (a.hashCode() == b.hashCode()));
    }
}
