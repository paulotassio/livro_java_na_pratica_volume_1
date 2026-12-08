/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Seção 8.7 — Montando textos com StringBuilder
 */
void main() {
    StringBuilder sb = new StringBuilder();
    for (int i = 1; i <= 5; i++) {
        sb.append("Item ").append(i);
        if (i < 5) {
            sb.append(", ");
        }
    }
    String resultado = sb.toString();
    IO.println(resultado);
}
