/*
 * Java na prática — Volume 1
 * Capítulo 21 — ArrayList e listas
 * Gabarito — Questão 5
 * Trecho incompleto, citado no texto do livro: não é um programa completo.
 */
void remover() {
    List<Contato> encontrados = agenda.buscar(IO.readln("Parte do nome: "));
    if (encontrados.isEmpty()) {
        IO.println("Nenhum contato encontrado.");
        return;
    }
    Contato escolhido;
    if (encontrados.size() == 1) {
        escolhido = encontrados.getFirst();
        String resposta = IO.readln("Remover " + escolhido.nome() + "? (S/N) ");
        if (!resposta.strip().equalsIgnoreCase("S")) {
            IO.println("Remoção cancelada.");
            return;
        }
    } else {
        for (int i = 0; i < encontrados.size(); i++) {
            IO.println((i + 1) + " - " + encontrados.get(i).nome());
        }
        int numero = lerInteiro("Número do contato a remover (0 para cancelar): ");
        if (numero < 1 || numero > encontrados.size()) {
            IO.println("Remoção cancelada.");
            return;
        }
        escolhido = encontrados.get(numero - 1);
    }
    agenda.remover(escolhido.nome());
    IO.println(escolhido.nome() + " removido.");
}
