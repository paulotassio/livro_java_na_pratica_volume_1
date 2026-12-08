/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.7 — Projeto final: agenda de contatos
 * No livro: arquivo Contato.java
 */
package exemplo08;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public record Contato(String nome, String telefone, String email, LocalDate aniversario)
        implements Comparable<Contato> {

    public static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public Contato {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        nome = nome.strip();
        telefone = telefone == null ? "" : telefone.strip();
        email = email == null ? "" : email.strip().toLowerCase();
    }

    public String paraCsv() {
        String data = aniversario == null ? "" : aniversario.format(FORMATO);
        return String.join(";", nome, telefone, email, data);
    }

    public static Contato deCsv(String linha) {
        String[] c = linha.split(";", -1);
        if (c.length != 4) {
            throw new IllegalArgumentException("Linha inválida: " + linha);
        }
        LocalDate data = c[3].isBlank() ? null : LocalDate.parse(c[3], FORMATO);
        return new Contato(c[0], c[1], c[2], data);
    }

    @Override
    public int compareTo(Contato outro) {
        return nome.compareToIgnoreCase(outro.nome);
    }

    @Override
    public String toString() {
        String data = aniversario == null ? "—" : aniversario.format(FORMATO);
        return "%-15s %-16s %-22s %s".formatted(nome, telefone, email, data);
    }
}
