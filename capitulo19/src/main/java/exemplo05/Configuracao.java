/*
 * Java na prática — Volume 1
 * Capítulo 19 — Lançando e criando exceções
 * Seção 19.6 — Encadeando exceções
 * No livro: arquivo Configuracao.java
 */
package exemplo05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuracao {

    public static String carregar(String arquivo) {
        try {
            return Files.readString(Path.of(arquivo));
        } catch (IOException e) {
            throw new ConfiguracaoException("Configuração indisponível: " + arquivo, e);
        }
    }
}
