/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.4 — Pastas e informações sobre arquivos
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

void main() throws IOException {
    Path pasta = Path.of("relatorios", "2026");
    Files.createDirectories(pasta);

    Path arquivo = pasta.resolve("dezembro.txt");
    Files.writeString(arquivo, "Vendas de dezembro: R$ 18.450,00\n");

    IO.println("Pasta existe? " + Files.isDirectory(pasta));
    IO.println("Arquivo: " + arquivo);
    IO.println("Nome: " + arquivo.getFileName());
    IO.println("Tamanho: " + Files.size(arquivo) + " bytes");

    Path copia = pasta.resolve("dezembro-copia.txt");
    Files.copy(arquivo, copia);
    IO.println("Cópia existe? " + Files.exists(copia));
    Files.delete(copia);
    IO.println("Cópia existe depois de apagar? " + Files.exists(copia));
}
