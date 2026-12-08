/*
 * Java na prática — Volume 1
 * Capítulo 10 — Classes e objetos
 * Gabarito — Questão 2
 * No livro: arquivo Aluno.java
 */
package questao2;

public class Aluno {
    String nome;
    double nota1;
    double nota2;
    double nota3;

    double media() {
        return (nota1 + nota2 + nota3) / 3;
    }

    String situacao() {
        double m = media();
        if (m >= 7) {
            return "Aprovado";
        } else if (m >= 5) {
            return "Recuperação";
        }
        return "Reprovado";
    }
}
