/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Seção 21.7 — Projeto final: agenda de contatos
 * No livro: arquivo Principal.java
 * Valores digitados no exemplo do livro: 1 | Paulo Tássio | (91) 98888-1111 | paulo@exemplo.com | 20/05/1990 | 1 | Ana Lima | (91) 97777-2222 | ana@exemplo.com | 03/05/1995 | 1 | ana lima | (Enter) | (Enter) | (Enter) | 1 | Bruno Costa | (94) 96666-3333 | (Enter) | 31/02/2000 | 15/12/1988 | 2 | 3 | ana | 4 | 5 | 5 | Bruno | 0
 */
package exemplo08;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class Principal {
    private final Agenda agenda = new Agenda(Path.of("contatos.csv"));

    void main() {
        try {
            Files.deleteIfExists(Path.of("contatos.csv"));   // começa vazia, para o exemplo do livro
            int ignoradas = agenda.carregar();
            IO.println("Agenda carregada com " + agenda.quantidade() + " contatos."
                    + (ignoradas > 0 ? " Linhas ignoradas: " + ignoradas : ""));
        } catch (IOException e) {
            IO.println("Não foi possível ler a agenda: " + e.getMessage());
        }

        int opcao;
        do {
            IO.print("""

                === AGENDA ===
                1 - Adicionar contato
                2 - Listar todos
                3 - Buscar por nome
                4 - Aniversariantes do mês
                5 - Remover contato
                0 - Sair
                """);
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1 -> adicionar();
                case 2 -> mostrar(agenda.todosEmOrdem());
                case 3 -> mostrar(agenda.buscar(IO.readln("Parte do nome: ")));
                case 4 -> mostrar(agenda.aniversariantes(lerInteiro("Mês (1 a 12): ")));
                case 5 -> remover();
                case 0 -> salvar();
                default -> IO.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    void adicionar() {
        try {
            String nome = IO.readln("Nome: ");
            String telefone = IO.readln("Telefone: ");
            String email = IO.readln("E-mail: ");
            LocalDate aniversario = lerData("Aniversário (dd/mm/aaaa, vazio se não souber): ");
            agenda.adicionar(new Contato(nome, telefone, email, aniversario));
            IO.println("Contato adicionado.");
        } catch (ContatoDuplicadoException | IllegalArgumentException e) {
            IO.println("Não foi possível adicionar: " + e.getMessage());
        }
    }

    void remover() {
        String nome = IO.readln("Nome do contato a remover: ");
        IO.println(agenda.remover(nome) ? "Contato removido." : "Contato não encontrado.");
    }

    void salvar() {
        try {
            agenda.salvar();
            IO.println("Agenda salva com " + agenda.quantidade() + " contatos. Até logo!");
        } catch (IOException e) {
            IO.println("ATENÇÃO: a agenda não foi salva (" + e.getMessage() + ").");
        }
    }

    void mostrar(List<Contato> lista) {
        if (lista.isEmpty()) {
            IO.println("Nenhum contato encontrado.");
            return;
        }
        for (Contato c : lista) {
            IO.println(c);
        }
        IO.println("(" + lista.size() + " contato" + (lista.size() > 1 ? "s" : "") + ")");
    }

    int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(mensagem).strip());
            } catch (NumberFormatException e) {
                IO.println("Digite um número inteiro.");
            }
        }
    }

    LocalDate lerData(String mensagem) {
        while (true) {
            String texto = IO.readln(mensagem).strip();
            if (texto.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(texto, Contato.FORMATO);
            } catch (DateTimeParseException e) {
                IO.println("Data inválida. Use o formato dd/mm/aaaa.");
            }
        }
    }
}
