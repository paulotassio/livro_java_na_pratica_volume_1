/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Exercícios práticos — enunciado da questão 5
 * Código do enunciado do exercício (para corrigir ou analisar).
 */
public class Principal {

    void main() {
        Pessoa p1 = new PessoaFisica("Ana", "111.222.333-44");
        Object p2 = new PessoaFisica("Ana Maria", "11122233344");
        IO.println(p1.equals(p2));
        IO.println(p1);
        IO.println(p1 instanceof Pessoa);
        IO.println(p2 instanceof PessoaJuridica);
    }
}
