/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.4 — Percorrendo e alterando uma lista
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<Integer> numeros = new ArrayList<>(List.of(4, 7, 10, 13, 16));
    for (int i = numeros.size() - 1; i >= 0; i--) {
        if (numeros.get(i) % 2 != 0) {
            numeros.remove(i);
        }
    }
    IO.println(numeros);
}
