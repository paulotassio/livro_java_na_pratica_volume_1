/*
 * Java na prática — Volume 1
 * Capítulo 9 — Vetores e matrizes
 * Gabarito — Questão 5
 */
int digitoVerificador(int[] d, int quantidade) {
    int soma = 0;
    int peso = quantidade + 1;
    for (int i = 0; i < quantidade; i++) {
        soma += d[i] * peso;
        peso--;
    }
    int resto = soma % 11;
    return resto < 2 ? 0 : 11 - resto;
}

boolean cpfValido(String cpf) {
    if (cpf.length() != 11) {
        return false;
    }
    int[] d = new int[11];
    for (int i = 0; i < 11; i++) {
        d[i] = Character.getNumericValue(cpf.charAt(i));
    }
    return digitoVerificador(d, 9) == d[9] && digitoVerificador(d, 10) == d[10];
}

void main() {
    IO.println("52998224725: " + cpfValido("52998224725"));
    IO.println("52998224726: " + cpfValido("52998224726"));
}
