/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Exercícios práticos — enunciado da questão 4
 * Código do enunciado do exercício (para corrigir ou analisar).
 */
void main() {
    int[] numeros = {10, 20, 30};
    try {
        int i = Integer.parseInt(IO.readln("Índice: "));
        IO.println(numeros[i]);
    } catch (Exception e) {
    } catch (ArrayIndexOutOfBoundsException e) {
        IO.println("Índice inválido.");
    }
}
