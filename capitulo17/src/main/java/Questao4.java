/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: 20/05/1990
 */
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

void main() {
    DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter diaSemana = DateTimeFormatter.ofPattern("EEEE", Locale.of("pt", "BR"));
    LocalDate hoje = LocalDate.of(2026, 12, 8);

    LocalDate nascimento = LocalDate.parse(IO.readln("Data de nascimento: "), br);
    int idade = Period.between(nascimento, hoje).getYears();

    LocalDate proximo = nascimento.withYear(hoje.getYear());
    if (!proximo.isAfter(hoje)) {
        proximo = proximo.plusYears(1);
    }

    IO.println("Idade: " + idade + " anos");
    IO.println("Dia da semana do nascimento: " + nascimento.format(diaSemana));
    IO.println("Faltam " + ChronoUnit.DAYS.between(hoje, proximo) + " dias para o próximo aniversário.");
}
