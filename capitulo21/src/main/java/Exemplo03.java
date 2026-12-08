/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.3 — Listas de números
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<Integer> notas = new ArrayList<>();
    notas.add(8);
    notas.add(5);
    notas.add(10);
    notas.add(7);

    int soma = 0;
    for (int n : notas) {
        soma += n;
    }
    IO.println("Notas: " + notas);
    IO.println("Média: " + (double) soma / notas.size());
}
