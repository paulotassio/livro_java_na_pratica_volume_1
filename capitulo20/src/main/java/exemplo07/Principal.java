/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.7 — Corrigindo um cadastro em arquivo
 * No livro: arquivo Principal.java
 */
package exemplo07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Principal {

    void main() throws IOException {
        Path arquivo = Path.of("usuarios.txt");
        Files.deleteIfExists(arquivo);
        Usuario[] novos = { new Usuario("Ana", "Belém"), new Usuario("Bruno", "Santarém") };
        for (Usuario u : novos) {
            try {
                u.salvar(arquivo);
                IO.println("Usuário " + u.nome() + " salvo.");
            } catch (IOException e) {
                IO.println("Não foi possível salvar " + u.nome() + ": " + e.getMessage());
            }
        }
        IO.print(Files.readString(arquivo));
    }
}
