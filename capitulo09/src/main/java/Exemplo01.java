/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.1 — Criando um vetor
 */
void main() {
    String[] dias = {"dom", "seg", "ter", "qua", "qui", "sex", "sáb"};
    double[] notas = {7.5, 8.0, 6.5, 9.0};

    IO.println(dias[0]);
    IO.println(dias[6]);
    IO.println(notas[2]);
    IO.println("Quantidade de notas: " + notas.length);
}
