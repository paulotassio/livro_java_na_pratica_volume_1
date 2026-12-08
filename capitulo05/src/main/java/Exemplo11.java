/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.7 — Escolhendo entre vários valores com switch
 * Valores digitados no exemplo do livro: sábado
 */
void main() {
    String dia = IO.readln("Dia: ");
    switch (dia) {
        case "sábado", "domingo" -> IO.println("Fim de semana!");
        case "segunda", "terça", "quarta", "quinta", "sexta" -> IO.println("Dia útil.");
        default -> IO.println("Dia não reconhecido.");
    }
}
