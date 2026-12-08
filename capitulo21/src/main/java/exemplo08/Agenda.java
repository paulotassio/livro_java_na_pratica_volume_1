/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.7 — Projeto final: agenda de contatos
 * No livro: arquivo Agenda.java
 */
package exemplo08;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Agenda {
    private final List<Contato> contatos = new ArrayList<>();
    private final Path arquivo;

    public Agenda(Path arquivo) {
        this.arquivo = arquivo;
    }

    public void adicionar(Contato novo) throws ContatoDuplicadoException {
        for (Contato c : contatos) {
            if (c.nome().equalsIgnoreCase(novo.nome())) {
                throw new ContatoDuplicadoException(novo.nome());
            }
        }
        contatos.add(novo);
    }

    public boolean remover(String nome) {
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).nome().equalsIgnoreCase(nome.strip())) {
                contatos.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Contato> buscar(String trecho) {
        List<Contato> encontrados = new ArrayList<>();
        String procurado = trecho.strip().toLowerCase();
        for (Contato c : contatos) {
            if (c.nome().toLowerCase().contains(procurado)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    public List<Contato> aniversariantes(int mes) {
        List<Contato> resultado = new ArrayList<>();
        for (Contato c : contatos) {
            if (c.aniversario() != null && c.aniversario().getMonthValue() == mes) {
                resultado.add(c);
            }
        }
        resultado.sort((a, b) -> a.aniversario().getDayOfMonth() - b.aniversario().getDayOfMonth());
        return resultado;
    }

    public List<Contato> todosEmOrdem() {
        List<Contato> copia = new ArrayList<>(contatos);
        Collections.sort(copia);
        return copia;
    }

    public int quantidade() {
        return contatos.size();
    }

    public void salvar() throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Contato c : contatos) {
            linhas.add(c.paraCsv());
        }
        Files.write(arquivo, linhas);
    }

    public int carregar() throws IOException {
        if (!Files.exists(arquivo)) {
            return 0;
        }
        int ignoradas = 0;
        for (String linha : Files.readAllLines(arquivo)) {
            try {
                adicionar(Contato.deCsv(linha));
            } catch (IllegalArgumentException | ContatoDuplicadoException e) {
                ignoradas++;
            }
        }
        return ignoradas;
    }
}
