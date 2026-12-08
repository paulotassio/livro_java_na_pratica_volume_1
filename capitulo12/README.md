# Capítulo 12 — Construtores e sobrecarga

Projeto do NetBeans com os programas do Capítulo 12 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 12.1 — O que é um construtor | Principal.java, Produto.java |  |
| `exemplo02/` | Seção 12.1 — O que é um construtor | Principal.java, Produto.java | não compila de propósito (fora do projeto) |
| `exemplo03/` | Seção 12.2 — Validando no construtor | Conta.java, Principal.java |  |
| `exemplo04/` | Seção 12.3 — Sobrecarga de construtores | Principal.java, Produto.java |  |
| `exemplo05/` | Seção 12.4 — Construtores flexíveis | Principal.java, Temperatura.java |  |
| `exemplo06/` | Seção 12.5 — Sobrecarga de métodos | Frete.java, Principal.java |  |
| `questao1/` | Gabarito, Questão 1 | Livro.java, Principal.java |  |
| `questao2/` | Gabarito, Questão 2 | Horario.java, Principal.java |  |
| `questao3/` | Gabarito, Questão 3 | Principal.java, Retangulo.java |  |
| `questao4/` | Gabarito, Questão 4 | Estatistica.java, Principal.java |  |
| `questao5/` | Gabarito, Questão 5 | Aluno.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.
