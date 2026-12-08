/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.3 — Trabalhando com linhas
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws IOException {
    Path arquivo = Path.of("compras.txt");
    Files.writeString(arquivo, "arroz\nfeijão\ncafé\nleite\n");

    List<String> linhas = Files.readAllLines(arquivo);
    IO.println("O arquivo tem " + linhas.size() + " linhas:");
    int numero = 1;
    for (String linha : linhas) {
        IO.println(numero + ". " + linha);
        numero++;
    }
}
