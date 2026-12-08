/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.4 — Comparando textos
 * Valores digitados no exemplo do livro: SIM
 */
void main() {
    String resposta = IO.readln("Deseja continuar (sim/não)? ");
    if (resposta.equalsIgnoreCase("sim")) {
        IO.println("Continuando…");
    } else {
        IO.println("Encerrando.");
    }
}
