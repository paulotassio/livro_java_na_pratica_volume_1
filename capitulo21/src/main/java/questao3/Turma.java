/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 3
 * No livro: arquivo Turma.java
 */
package questao3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Turma {
    private final String codigo;
    private final int vagas;
    private final List<Aluno> alunos = new ArrayList<>();

    public Turma(String codigo, int vagas) {
        this.codigo = codigo;
        this.vagas = vagas;
    }

    public boolean matricular(Aluno aluno) {
        if (alunos.size() == vagas || alunos.contains(aluno)) {
            return false;
        }
        alunos.add(aluno);
        return true;
    }

    public boolean cancelarMatricula(String matricula) {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).matricula().equals(matricula)) {
                alunos.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Aluno> alunosOrdenados() {
        List<Aluno> copia = new ArrayList<>(alunos);
        copia.sort(Comparator.comparing(Aluno::nome));
        return copia;
    }

    public String getCodigo() {
        return codigo;
    }
}
