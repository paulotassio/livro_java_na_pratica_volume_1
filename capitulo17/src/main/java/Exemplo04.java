/*
 * Java na prática — Volume 1
 * Capítulo 17 — Associação, agregação e composição
 * Seção 17.5 — Trabalhando com datas
 */
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

void main() {
    DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    LocalDate compra = LocalDate.of(2026, 12, 8);
    LocalDate entrega = compra.plusDays(7);
    LocalDate vencimento = LocalDate.parse("05/01/2027", br);

    IO.println("Compra:     " + compra.format(br));
    IO.println("Entrega:    " + entrega.format(br) + " (" + entrega.getDayOfWeek() + ")");
    IO.println("Vencimento: " + vencimento.format(br));
    IO.println("Dias até o vencimento: " + ChronoUnit.DAYS.between(compra, vencimento));
    IO.println("Vencimento depois da entrega? " + vencimento.isAfter(entrega));

    LocalDate nascimento = LocalDate.of(1990, 5, 20);
    Period idade = Period.between(nascimento, compra);
    IO.println("Idade: " + idade.getYears() + " anos, " + idade.getMonths() + " meses");
}
