/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.1 — Criando uma lista
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<String> compras = new ArrayList<>();
    compras.add("arroz");
    compras.add("feijão");
    compras.add("café");

    IO.println(compras);
    IO.println("Itens: " + compras.size());
    IO.println("Primeiro: " + compras.get(0));

    compras.add("açúcar");
    compras.add(1, "leite");
    IO.println(compras);
}
