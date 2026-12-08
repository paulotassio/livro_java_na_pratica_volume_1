/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.8 — Exemplo completo: calculadora simples
 * Valores digitados no exemplo do livro: 15 | / | 4
 */
void main() {
    double a = Double.parseDouble(IO.readln("Primeiro número: ").replace(",", "."));
    String operacao = IO.readln("Operação (+, -, *, /): ");
    double b = Double.parseDouble(IO.readln("Segundo número: ").replace(",", "."));

    if (operacao.equals("/") && b == 0) {
        IO.println("Não é possível dividir por zero.");
    } else {
        double resultado = switch (operacao) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> {
                IO.println("Operação inválida. Considerando zero.");
                yield 0;
            }
        };
        IO.println("Resultado: " + resultado);
    }
}
