/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.7 — Exemplo: uma calculadora com memória
 * No livro: arquivo Calculadora.java
 */
package exemplo05;

public class Calculadora {
    double memoria;

    void somar(double valor) {
        memoria += valor;
    }

    void subtrair(double valor) {
        memoria -= valor;
    }

    void multiplicar(double valor) {
        memoria *= valor;
    }

    boolean dividir(double valor) {
        if (valor == 0) {
            return false;
        }
        memoria /= valor;
        return true;
    }

    void limpar() {
        memoria = 0;
    }

    double resultado() {
        return memoria;
    }
}
