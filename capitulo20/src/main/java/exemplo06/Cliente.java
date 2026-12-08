/*
 * Java na prática — Volume 1
 * Capítulo 20 — Arquivos de texto
 * Seção 20.6 — O formato CSV
 * No livro: arquivo Cliente.java
 */
package exemplo06;

public record Cliente(String nome, String email, String cidade) {

    public static final String CABECALHO = "nome;email;cidade";

    public String paraCsv() {
        return nome + ";" + email + ";" + cidade;
    }

    public static Cliente deCsv(String linha) {
        String[] campos = linha.split(";");
        if (campos.length != 3) {
            throw new IllegalArgumentException("Linha inválida: " + linha);
        }
        return new Cliente(campos[0].strip(), campos[1].strip(), campos[2].strip());
    }
}
