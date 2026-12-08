# Capítulo 17 — Associação, agregação e composição

Projeto do NetBeans com os programas do Capítulo 17 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 17.1 — Associação: um objeto conhece outro | Cliente.java, Endereco.java, Principal.java |  |
| `exemplo02/` | Seção 17.2 — Relacionamentos com muitos objetos | Aluno.java, Principal.java, Turma.java |  |
| `exemplo03/` | Seção 17.3 — Agregação e composição | ItemPedido.java, Pedido.java, Principal.java, Produto.java |  |
| `Exemplo04.java` | Seção 17.5 — Trabalhando com datas |  |  |
| `questao1/` | Gabarito, Questão 1 | Contato.java, Pessoa.java, Principal.java |  |
| `questao2/` | Gabarito, Questão 2 | Musica.java, Playlist.java, Principal.java |  |
| `questao3/` | Gabarito, Questão 3 | LinhaNota.java, NotaFiscal.java, Principal.java |  |
| `Questao4.java` | Gabarito, Questão 4 |  | pede dados ao usuário |
| `questao5/` | Gabarito, Questão 5 | Biblioteca.java, Emprestimo.java, Livro.java, Principal.java |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.
