/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.7 — Corrigindo um cadastro em arquivo
 * No livro: arquivo Usuario.java
 */
package exemplo07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

public record Usuario(String nome, String cidade) {

    public void salvar(Path arquivo) throws IOException {
        String registro = "nome: %s%ncidade: %s%n---%n".formatted(nome, cidade);
        Files.writeString(arquivo, registro, CREATE, APPEND);
    }
}
