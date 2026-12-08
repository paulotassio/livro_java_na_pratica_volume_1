/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.2 — Percorrendo um vetor
 * Valores digitados no exemplo do livro: 7 | 9,5 | 6 | 8 | 5,5
 */
void main() {
    double[] notas = new double[5];
    for (int i = 0; i < notas.length; i++) {
        notas[i] = Double.parseDouble(IO.readln("Nota do aluno " + (i + 1) + ": ").replace(",", "."));
    }

    double soma = 0;
    for (int i = 0; i < notas.length; i++) {
        soma += notas[i];
    }
    double media = soma / notas.length;
    IO.println("Média da turma: %.2f".formatted(media));

    IO.println("Alunos acima da média:");
    for (int i = 0; i < notas.length; i++) {
        if (notas[i] > media) {
            IO.println("  aluno %d (nota %.1f)".formatted(i + 1, notas[i]));
        }
    }
}
