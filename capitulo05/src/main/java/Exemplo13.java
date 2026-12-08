/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.7 — Escolhendo entre vários valores com switch
 * Valores digitados no exemplo do livro: 3
 */
void main() {
    int mes = Integer.parseInt(IO.readln("Mês (1 a 12): "));
    String estacao = switch (mes) {
        case 12, 1, 2 -> "verão";
        case 3, 4, 5 -> "outono";
        case 6, 7, 8 -> "inverno";
        case 9, 10, 11 -> "primavera";
        default -> {
            IO.println("Mês inválido!");
            yield "desconhecida";
        }
    };
    IO.println("Estação no hemisfério sul: " + estacao);
}
