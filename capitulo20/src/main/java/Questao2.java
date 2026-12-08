/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Gabarito — Questão 2
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws IOException {
    Path arquivo = Path.of("texto.txt");
    Files.writeString(arquivo, "Java na prática\n\nProgramar é resolver problemas,\num passo de cada vez.\n");

    List<String> linhas = Files.readAllLines(arquivo);
    int palavras = 0;
    int caracteres = 0;
    for (String linha : linhas) {
        caracteres += linha.length();
        if (!linha.isBlank()) {
            palavras += linha.strip().split("\\s+").length;
        }
    }
    IO.println("Linhas: " + linhas.size());
    IO.println("Palavras: " + palavras);
    IO.println("Caracteres (sem as quebras de linha): " + caracteres);
}
