/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.3 — Trabalhando com linhas
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

void registrar(Path log, String evento) throws IOException {
    String linha = LocalDate.of(2026, 12, 8) + " " + evento + "\n";
    Files.writeString(log, linha, CREATE, APPEND);
}

void main() throws IOException {
    Path log = Path.of("eventos.log");
    Files.deleteIfExists(log);
    registrar(log, "sistema iniciado");
    registrar(log, "usuário ana entrou");
    registrar(log, "relatório gerado");
    IO.print(Files.readString(log));
}
