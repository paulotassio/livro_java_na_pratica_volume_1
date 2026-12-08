# Capítulo 11 — Encapsulamento e modificadores

Projeto do NetBeans com os programas do Capítulo 11 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 11.1 — O problema dos atributos expostos | Conta.java, Principal.java |  |
| `exemplo02/` | Seção 11.2 — Atributos privados | Conta.java, Principal.java | não compila de propósito (fora do projeto) |
| `exemplo03/` | Seção 11.2 — Atributos privados | Conta.java, Principal.java |  |
| `exemplo04/` | Seção 11.3 — Getters e setters | Principal.java, Produto.java |  |
| `exemplo05/` | Seção 11.5 — Membros estáticos | Conta.java, Principal.java |  |
| `exemplo06/` | Seção 11.5 — Membros estáticos | Conversor.java, Principal.java | pede dados ao usuário |
| `trechos/Trecho01.java` | Seção 11.6 — O modificador final |  | fora do projeto |
| `questao1/` | Gabarito, Questão 1 | Principal.java, Retangulo.java |  |
| `questao2/` | Gabarito, Questão 2 | Principal.java, Termometro.java |  |
| `questao3/` | Gabarito, Questão 3 | Pedido.java, Principal.java |  |
| `questao4/` | Gabarito, Questão 4 | Principal.java, Validador.java |  |
| `questao5/` | Gabarito, Questão 5 | Cofrinho.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.
