/*
 * Java na prática — Volume 1
 * Capítulo 5 — Estruturas de decisão
 * Seção 5.7 — Escolhendo entre vários valores com switch
 */
void main() {
    int opcao = 2;
    switch (opcao) {
        case 1:
            IO.println("Cadastrar");
            break;
        case 2:
            IO.println("Listar");
            break;
        default:
            IO.println("Opção inválida");
    }
}
