/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: Bruno | ana | Carlos | Alice | (Enter)
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

void main() {
    List<String> nomes = new ArrayList<>();
    String nome = IO.readln("Nome (vazio para encerrar): ");
    while (!nome.isBlank()) {
        nomes.add(nome.strip());
        nome = IO.readln("Nome (vazio para encerrar): ");
    }
    Collections.sort(nomes, String.CASE_INSENSITIVE_ORDER);
    IO.println("Em ordem: " + nomes);
    IO.println("Quantidade: " + nomes.size());

    List<String> comA = new ArrayList<>();
    for (String n : nomes) {
        if (n.toUpperCase().startsWith("A")) {
            comA.add(n);
        }
    }
    IO.println("Começam com A: " + comA);
}
