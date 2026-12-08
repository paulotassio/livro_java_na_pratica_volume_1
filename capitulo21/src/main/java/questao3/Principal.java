/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 3
 * No livro: arquivo Principal.java
 */
package questao3;

public class Principal {

    void main() {
        Turma t = new Turma("POO-1", 3);
        t.matricular(new Aluno("2026003", "Carla Dias"));
        t.matricular(new Aluno("2026001", "Ana Lima"));
        t.matricular(new Aluno("2026002", "Bruno Costa"));
        IO.println("Quarta matrícula aceita? " + t.matricular(new Aluno("2026004", "Davi Melo")));
        t.cancelarMatricula("2026002");
        IO.println("Quarta matrícula aceita agora? " + t.matricular(new Aluno("2026004", "Davi Melo")));
        for (Aluno a : t.alunosOrdenados()) {
            IO.println(a.matricula() + " " + a.nome());
        }
    }
}
