/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.2 — Relacionamentos com muitos objetos
 * No livro: arquivo Turma.java
 */
package exemplo02;

public class Turma {
    private final String codigo;
    private final Aluno[] alunos;
    private int quantidade;

    public Turma(String codigo, int capacidade) {
        this.codigo = codigo;
        this.alunos = new Aluno[capacidade];
        this.quantidade = 0;
    }

    public boolean matricular(Aluno aluno) {
        if (quantidade == alunos.length) {
            return false;
        }
        alunos[quantidade] = aluno;
        quantidade++;
        return true;
    }

    public void listar() {
        IO.println("Turma " + codigo + " (" + quantidade + "/" + alunos.length + " vagas ocupadas)");
        for (int i = 0; i < quantidade; i++) {
            IO.println("  " + alunos[i].matricula() + " — " + alunos[i].nome());
        }
    }
}
