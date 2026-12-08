/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.5 — Exceções verificadas e não verificadas
 * Erro proposital: o programa termina com uma exceção, como mostrado no livro.
 */
import java.nio.file.Files;
import java.nio.file.Path;

void main() {
    String conteudo = Files.readString(Path.of("dados.txt"));
    IO.println(conteudo);
}
