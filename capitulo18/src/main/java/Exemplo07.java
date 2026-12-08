/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.5 — Exceções verificadas e não verificadas
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

void main() {
    try {
        String conteudo = Files.readString(Path.of("arquivo-que-nao-existe.txt"));
        IO.println(conteudo);
    } catch (IOException e) {
        IO.println("Não foi possível ler o arquivo: " + e.getMessage());
    }
}
