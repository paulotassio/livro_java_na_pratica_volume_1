/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.6 — Matrizes
 */
void main() {
    String[] alunos = {"Ana", "Bruno", "Carla", "Davi"};
    double[][] notas = {
        {8.0, 7.5, 9.0},
        {6.0, 5.5, 7.0},
        {9.5, 9.0, 10.0},
        {7.0, 8.0, 6.5}
    };

    IO.println("%-8s %6s %6s %6s %7s".formatted("Aluno", "P1", "P2", "P3", "Média"));
    for (int i = 0; i < notas.length; i++) {
        IO.print("%-8s".formatted(alunos[i]));
        double soma = 0;
        for (int j = 0; j < notas[i].length; j++) {
            IO.print(" %6.1f".formatted(notas[i][j]));
            soma += notas[i][j];
        }
        IO.println(" %7.2f".formatted(soma / notas[i].length));
    }

    IO.print("%-8s".formatted("Média"));
    for (int j = 0; j < notas[0].length; j++) {
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i][j];
        }
        IO.print(" %6.2f".formatted(soma / notas.length));
    }
    IO.println();
}
