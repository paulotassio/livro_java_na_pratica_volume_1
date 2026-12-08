/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Gabarito — Questão 3
 */
boolean ehBissexto(int ano) {
    return (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
}

int diasNoMes(int mes, int ano) {
    return switch (mes) {
        case 2 -> ehBissexto(ano) ? 29 : 28;
        case 4, 6, 9, 11 -> 30;
        default -> 31;
    };
}

void main() {
    IO.println("Fevereiro de 2024: " + diasNoMes(2, 2024));
    IO.println("Fevereiro de 2025: " + diasNoMes(2, 2025));
    IO.println("Fevereiro de 2100: " + diasNoMes(2, 2100));
}
