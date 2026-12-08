/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.2 — Gravando e lendo um texto inteiro
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

void main() {
    Path arquivo = Path.of("recado.txt");
    String texto = """
        Lembrete:
        Comprar café e açúcar.
        Reunião às 15h.
        """;
    try {
        Files.writeString(arquivo, texto);
        IO.println("Arquivo gravado com " + Files.size(arquivo) + " bytes.");

        String lido = Files.readString(arquivo);
        IO.print(lido);
    } catch (IOException e) {
        IO.println("Erro ao acessar o arquivo: " + e.getMessage());
    }
}
