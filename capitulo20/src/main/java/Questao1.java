/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: Pagar a conta de luz | Ligar para o dentista | Estudar o Capítulo 21 | FIM
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws IOException {
    Path arquivo = Path.of("anotacoes.txt");
    StringBuilder sb = new StringBuilder();
    String linha = IO.readln("Anotação (FIM para encerrar): ");
    while (!linha.equalsIgnoreCase("FIM")) {
        sb.append(linha).append("\n");
        linha = IO.readln("Anotação (FIM para encerrar): ");
    }
    Files.writeString(arquivo, sb.toString());

    List<String> linhas = Files.readAllLines(arquivo);
    for (int i = 0; i < linhas.size(); i++) {
        IO.println((i + 1) + ". " + linhas.get(i));
    }
}
