/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.5 — Arquivos grandes: leitura e gravação em partes
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

void main() {
    Path arquivo = Path.of("medicoes.txt");

    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
        for (int hora = 0; hora < 24; hora += 6) {
            escritor.write("%02d:00;%.1f".formatted(hora, 24.5 + hora * 0.4));
            escritor.newLine();
        }
    } catch (IOException e) {
        IO.println("Erro ao gravar: " + e.getMessage());
        return;
    }

    double soma = 0;
    int quantidade = 0;
    try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            String[] partes = linha.split(";");
            double temperatura = Double.parseDouble(partes[1].replace(",", "."));
            IO.println(partes[0] + " → " + temperatura + " °C");
            soma += temperatura;
            quantidade++;
        }
    } catch (IOException e) {
        IO.println("Erro ao ler: " + e.getMessage());
    }
    IO.println("Média: %.2f °C".formatted(soma / quantidade));
}
