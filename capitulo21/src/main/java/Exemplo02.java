/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.2 — Os principais métodos
 */
import java.util.ArrayList;
import java.util.List;

void main() {
    List<String> fila = new ArrayList<>();
    fila.add("Ana");
    fila.add("Bruno");
    fila.add("Carla");
    fila.add("Davi");

    fila.set(1, "Beatriz");
    IO.println("Depois do set: " + fila);

    String atendido = fila.remove(0);
    IO.println("Atendido: " + atendido + " → fila: " + fila);

    boolean saiu = fila.remove("Carla");
    IO.println("Carla saiu? " + saiu + " → fila: " + fila);

    IO.println("Davi está na fila? " + fila.contains("Davi"));
    IO.println("Posição de Davi: " + fila.indexOf("Davi"));
    IO.println("Eduardo está na fila? " + fila.contains("Eduardo"));

    fila.clear();
    IO.println("Fila vazia? " + fila.isEmpty());
}
