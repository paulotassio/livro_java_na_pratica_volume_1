/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: pa
 */
void main() {
    String sigla = IO.readln("Sigla: ").toUpperCase();
    String resposta = switch (sigla) {
        case "AC" -> "Acre — capital: Rio Branco";
        case "AM" -> "Amazonas — capital: Manaus";
        case "AP" -> "Amapá — capital: Macapá";
        case "PA" -> "Pará — capital: Belém";
        case "RO" -> "Rondônia — capital: Porto Velho";
        case "RR" -> "Roraima — capital: Boa Vista";
        case "TO" -> "Tocantins — capital: Palmas";
        default -> "Estado não pertence à região Norte.";
    };
    IO.println(resposta);
}
