/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Seção 9.2 — Percorrendo um vetor
 */
void main() {
    String[] frutas = {"maçã", "banana", "uva", "manga"};
    for (String fruta : frutas) {
        IO.println("- " + fruta);
    }
}
