/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.4 — Percorrendo e alterando uma lista
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<Integer> numeros = new ArrayList<>(List.of(4, 7, 10, 13, 16));
    for (Integer n : numeros) {
        if (n % 2 != 0) {
            numeros.remove(n);
        }
    }
}
