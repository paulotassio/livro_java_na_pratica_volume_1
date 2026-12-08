/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.4 — Métodos que ajudam a ler dados
 * Valores digitados no exemplo do livro: 4,5 | 2 | 3,2
 */
double lerDouble(String mensagem) {
    String texto = IO.readln(mensagem);
    return Double.parseDouble(texto.replace(",", "."));
}

void main() {
    double largura = lerDouble("Largura da parede (m): ");
    double altura = lerDouble("Altura da parede (m): ");
    double rendimento = lerDouble("Rendimento da tinta (m² por litro): ");

    double area = largura * altura;
    double litros = area / rendimento;
    IO.println("Área: %.2f m² — tinta necessária: %.2f litros".formatted(area, litros));
}
