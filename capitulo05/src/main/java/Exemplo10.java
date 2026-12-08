/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.7 — Escolhendo entre vários valores com switch
 * Valores digitados no exemplo do livro: 3
 */
void main() {
    int dia = Integer.parseInt(IO.readln("Dia da semana (1 a 7): "));
    switch (dia) {
        case 1 -> IO.println("Domingo");
        case 2 -> IO.println("Segunda-feira");
        case 3 -> IO.println("Terça-feira");
        case 4 -> IO.println("Quarta-feira");
        case 5 -> IO.println("Quinta-feira");
        case 6 -> IO.println("Sexta-feira");
        case 7 -> IO.println("Sábado");
        default -> IO.println("Dia inválido");
    }
}
