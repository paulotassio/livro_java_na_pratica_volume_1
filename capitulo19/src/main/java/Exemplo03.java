/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.3 — Declarando exceções com throws
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

String lerPrimeiraLinha(String arquivo) throws IOException {
    return Files.readAllLines(Path.of(arquivo)).getFirst();
}

void main() {
    try {
        IO.println(lerPrimeiraLinha("configuracao.txt"));
    } catch (IOException e) {
        IO.println("Não foi possível ler a configuração (" + e.getMessage() + ").");
        IO.println("Usando os valores padrão.");
    }
}
