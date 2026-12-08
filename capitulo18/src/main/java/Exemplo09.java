/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Seção 18.7 — try-with-resources
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

void main() {
    String dados = """
        Ana;8.5
        Bruno;7.0
        Carla;9.5
        """;
    try (BufferedReader leitor = new BufferedReader(new StringReader(dados))) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            String[] partes = linha.split(";");
            IO.println(partes[0] + " tirou " + partes[1]);
        }
    } catch (IOException e) {
        IO.println("Erro de leitura: " + e.getMessage());
    }
}
