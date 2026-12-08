/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.3 — Algoritmos básicos com vetores
 * Valores digitados no exemplo do livro: Carlos
 */
void main() {
    String[] alunos = {"Ana", "Bruno", "Carlos", "Débora"};
    String procurado = IO.readln("Nome a procurar: ");

    int posicao = -1;
    for (int i = 0; i < alunos.length; i++) {
        if (alunos[i].equalsIgnoreCase(procurado)) {
            posicao = i;
            break;
        }
    }

    if (posicao >= 0) {
        IO.println(procurado + " está na posição " + posicao + ".");
    } else {
        IO.println(procurado + " não foi encontrado.");
    }
}
