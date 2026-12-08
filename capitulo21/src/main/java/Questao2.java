/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 2
 */
import java.util.ArrayList;
import java.util.List;

List<Integer> semRepetidos(List<Integer> numeros) {
    List<Integer> resultado = new ArrayList<>();
    for (Integer n : numeros) {
        if (!resultado.contains(n)) {
            resultado.add(n);
        }
    }
    return resultado;
}

void main() {
    IO.println(semRepetidos(List.of(3, 1, 3, 2, 1, 3)));
}
