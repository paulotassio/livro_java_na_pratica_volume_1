/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.6 — O formato CSV
 * No livro: arquivo Principal.java
 */
package exemplo06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.APPEND;

public class Principal {

    void main() {
        Path arquivo = Path.of("clientes.csv");
        CadastroClientes cadastro = new CadastroClientes(arquivo);
        Cliente[] clientes = {
            new Cliente("Ana Lima", "ana@exemplo.com", "Belém"),
            new Cliente("Bruno Costa", "bruno@exemplo.com", "Castanhal"),
            new Cliente("Carla Dias", "carla@exemplo.com", "Marabá")
        };
        try {
            cadastro.salvar(clientes);
            Files.writeString(arquivo, "linha quebrada sem separadores\n", APPEND);
            cadastro.listar();
        } catch (IOException e) {
            IO.println("Erro no arquivo de clientes: " + e.getMessage());
        }
    }
}
