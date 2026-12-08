/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.6 — O formato CSV
 * No livro: arquivo CadastroClientes.java
 */
package exemplo06;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CadastroClientes {
    private final Path arquivo;

    public CadastroClientes(Path arquivo) {
        this.arquivo = arquivo;
    }

    public void salvar(Cliente[] clientes) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
            escritor.write(Cliente.CABECALHO);
            escritor.newLine();
            for (Cliente c : clientes) {
                escritor.write(c.paraCsv());
                escritor.newLine();
            }
        }
    }

    public void listar() throws IOException {
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            leitor.readLine();   // descarta o cabeçalho
            String linha;
            int numeroDaLinha = 1;
            while ((linha = leitor.readLine()) != null) {
                numeroDaLinha++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    Cliente c = Cliente.deCsv(linha);
                    IO.println("%-12s %-20s %s".formatted(c.nome(), c.email(), c.cidade()));
                } catch (IllegalArgumentException e) {
                    IO.println("(linha " + numeroDaLinha + " ignorada: formato inválido)");
                }
            }
        }
    }
}
