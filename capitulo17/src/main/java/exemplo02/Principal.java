/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.2 — Relacionamentos com muitos objetos
 * No livro: arquivo Principal.java
 */
package exemplo02;

public class Principal {

    void main() {
        Aluno ana = new Aluno("2026001", "Ana Lima");
        Aluno bruno = new Aluno("2026002", "Bruno Costa");
        Aluno carla = new Aluno("2026003", "Carla Dias");

        Turma java = new Turma("POO-1", 2);
        Turma banco = new Turma("BD-1", 30);

        java.matricular(ana);
        java.matricular(bruno);
        if (!java.matricular(carla)) {
            IO.println("Turma POO-1 lotada: " + carla.nome() + " não foi matriculada.");
        }
        banco.matricular(ana);
        banco.matricular(carla);

        java.listar();
        banco.listar();
    }
}
