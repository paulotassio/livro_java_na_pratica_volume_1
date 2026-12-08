/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Seção 10.7 — Exemplo: uma calculadora com memória
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() {
        Calculadora calc = new Calculadora();
        calc.somar(10);
        calc.multiplicar(3);
        calc.subtrair(6);
        IO.println("Resultado: " + calc.resultado());

        if (!calc.dividir(0)) {
            IO.println("Divisão por zero ignorada.");
        }
        calc.dividir(4);
        IO.println("Resultado: " + calc.resultado());

        calc.limpar();
        IO.println("Depois de limpar: " + calc.resultado());
    }
}
