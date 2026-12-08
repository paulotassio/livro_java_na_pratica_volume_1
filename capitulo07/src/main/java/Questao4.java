/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Gabarito — Questão 4
 * Valores digitados no exemplo do livro: 58 | 1,64
 */
double calcularImc(double peso, double altura) {
    return peso / (altura * altura);
}

String classificarImc(double imc) {
    if (imc < 18.5) {
        return "abaixo do peso";
    } else if (imc < 25) {
        return "peso normal";
    } else if (imc < 30) {
        return "sobrepeso";
    } else if (imc < 35) {
        return "obesidade grau I";
    } else if (imc < 40) {
        return "obesidade grau II";
    }
    return "obesidade grau III";
}

void main() {
    double peso = Double.parseDouble(IO.readln("Peso (kg): ").replace(",", "."));
    double altura = Double.parseDouble(IO.readln("Altura (m): ").replace(",", "."));
    double imc = calcularImc(peso, altura);
    IO.println("IMC: %.1f — %s".formatted(imc, classificarImc(imc)));
}
