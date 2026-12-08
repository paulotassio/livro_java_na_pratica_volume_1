/*
 * Java na prática — Volume 1
 * Capítulo 7 — Métodos
 * Seção 7.3 — Retornando um valor
 */
String classificarIdade(int idade) {
    if (idade < 12) {
        return "criança";
    }
    if (idade < 18) {
        return "adolescente";
    }
    if (idade < 60) {
        return "adulto";
    }
    return "idoso";
}

void main() {
    IO.println(classificarIdade(8));
    IO.println(classificarIdade(15));
    IO.println(classificarIdade(35));
    IO.println(classificarIdade(72));
}
