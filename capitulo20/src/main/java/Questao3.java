/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Gabarito — Questão 3
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

void main() throws IOException {
    Path notas = Path.of("notas.csv");
    Files.writeString(notas, """
        Ana;8.0;7.5;9.0
        Bruno;6.0;5.5;7.0
        Carla;9.5;9.0;10.0
        Davi;7.0;8.0;6.5
        """);

    List<String> saida = new ArrayList<>();
    for (String linha : Files.readAllLines(notas)) {
        String[] c = linha.split(";");
        double media = (Double.parseDouble(c[1]) + Double.parseDouble(c[2]) + Double.parseDouble(c[3])) / 3;
        String situacao = media >= 7 ? "Aprovado" : "Reprovado";
        saida.add(c[0] + ";" + String.format(Locale.ROOT, "%.2f", media) + ";" + situacao);
    }
    Path resultado = Path.of("resultado.csv");
    Files.write(resultado, saida);
    IO.print(Files.readString(resultado));
}
