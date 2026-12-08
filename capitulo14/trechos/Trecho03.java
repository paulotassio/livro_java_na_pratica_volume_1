/*
 * Java na prática — Volume 1
 * Capítulo 14 — Herança e a classe Object
 * Seção 14.7 — Impedindo a herança: final
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
public final class Cpf { ... }              // nenhuma classe pode estender Cpf

public class Conta {
    public final double getSaldo() { ... }  // as subclasses não podem sobrescrever
}
