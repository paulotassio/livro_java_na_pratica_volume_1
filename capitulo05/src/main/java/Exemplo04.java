/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.3 — Várias alternativas com else if
 * Valores digitados no exemplo do livro: 82 | 1,75
 */
void main() {
    double peso = Double.parseDouble(IO.readln("Peso (kg): ").replace(",", "."));
    double altura = Double.parseDouble(IO.readln("Altura (m): ").replace(",", "."));
    double imc = peso / (altura * altura);

    String classificacao;
    if (imc < 18.5) {
        classificacao = "abaixo do peso";
    } else if (imc < 25) {
        classificacao = "peso normal";
    } else if (imc < 30) {
        classificacao = "sobrepeso";
    } else if (imc < 35) {
        classificacao = "obesidade grau I";
    } else if (imc < 40) {
        classificacao = "obesidade grau II";
    } else {
        classificacao = "obesidade grau III";
    }
    IO.println("IMC: %.1f (%s)".formatted(imc, classificacao));
}
