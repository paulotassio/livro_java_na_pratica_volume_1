/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.5 — Listas imutáveis e coleções sequenciadas
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<String> diasUteis = List.of("seg", "ter", "qua", "qui", "sex");
    IO.println("Primeiro: " + diasUteis.getFirst() + ", último: " + diasUteis.getLast());
    IO.println("Ao contrário: " + diasUteis.reversed());

    List<String> historico = new ArrayList<>();
    historico.addLast("página 1");
    historico.addLast("página 2");
    historico.addFirst("início");
    IO.println(historico);
    IO.println("Removido do fim: " + historico.removeLast());
    IO.println(historico);
}
