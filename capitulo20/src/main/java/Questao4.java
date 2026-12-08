/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Gabarito — Questão 4
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

final Path LOG = Path.of("acessos.log");
final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

void registrarAcesso(String usuario, LocalDateTime momento) throws IOException {
    Files.writeString(LOG, momento.format(FORMATO) + " " + usuario + "\n", CREATE, APPEND);
}

void main() throws IOException {
    Files.deleteIfExists(LOG);
    LocalDateTime inicio = LocalDateTime.of(2026, 12, 8, 8, 30);
    registrarAcesso("ana", inicio);
    registrarAcesso("bruno", inicio.plusMinutes(12));
    registrarAcesso("ana", inicio.plusHours(2));
    registrarAcesso("carla", inicio.plusHours(5).plusMinutes(7));
    IO.print(Files.readString(LOG));
}
