/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Gabarito — Questão 5
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

void fazerBackup(Path origem, LocalDate hoje) {
    if (!Files.exists(origem)) {
        IO.println("O arquivo " + origem + " não existe; nada a copiar.");
        return;
    }
    try {
        Path pasta = Path.of("backup");
        Files.createDirectories(pasta);
        String nome = origem.getFileName().toString();
        int ponto = nome.lastIndexOf('.');
        String novoNome = nome.substring(0, ponto) + "-" + hoje + nome.substring(ponto);
        Path destino = pasta.resolve(novoNome);
        Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
        IO.println("Backup criado: " + destino.getFileName());
    } catch (IOException e) {
        IO.println("Falha no backup: " + e.getMessage());
    }
}

void main() throws IOException {
    Path clientes = Path.of("clientes.csv");
    Files.writeString(clientes, "Ana;Belém\nBruno;Castanhal\n");
    fazerBackup(clientes, LocalDate.of(2026, 12, 8));
    fazerBackup(Path.of("nao-existe.csv"), LocalDate.of(2026, 12, 8));
}
