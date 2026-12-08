/*
 * Java na prática — Volume 1
 * Capítulo 8 — Textos: String e StringBuilder
 * Gabarito — Questão 2
 */
String iniciais(String nomeCompleto) {
    String[] partes = nomeCompleto.strip().split(" ");
    StringBuilder sb = new StringBuilder();
    for (String parte : partes) {
        if (!parte.isEmpty()) {
            sb.append(Character.toUpperCase(parte.charAt(0))).append('.');
        }
    }
    return sb.toString();
}

void main() {
    IO.println(iniciais("maria da silva"));
    IO.println(iniciais("Paulo  Tássio Lima"));
}
