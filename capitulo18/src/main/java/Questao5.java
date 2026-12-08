/*
 * Java na prática — Volume 1
 * Capítulo 18 — Capturando exceções
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: 2026-12-25 | 31/04/2026 | 25/12/2026
 */
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

void main() {
    DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    LocalDate data = null;
    while (data == null) {
        try {
            data = LocalDate.parse(IO.readln("Data (dd/MM/aaaa): ").strip(), br);
        } catch (DateTimeParseException e) {
            IO.println("Data inválida, tente de novo.");
        }
    }
    IO.println(data.format(br) + " cai num(a) " + data.getDayOfWeek());
}
