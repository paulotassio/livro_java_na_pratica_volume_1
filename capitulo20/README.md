# Capítulo 20 — Arquivos de texto

Projeto do NetBeans com os programas do Capítulo 20 de *Java na prática — Volume 1*.
Abra esta pasta no NetBeans com **File → Open Project**. Para executar um exemplo,
abra o arquivo e use **Run → Run File** (Shift+F6).

| Arquivo ou pacote | Onde está no livro | Classes | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 20.1 — Caminhos |  | fora do projeto |
| `Exemplo01.java` | Seção 20.2 — Gravando e lendo um texto inteiro |  |  |
| `Exemplo02.java` | Seção 20.3 — Trabalhando com linhas |  |  |
| `Exemplo03.java` | Seção 20.3 — Trabalhando com linhas |  |  |
| `Exemplo04.java` | Seção 20.4 — Pastas e informações sobre arquivos |  |  |
| `Exemplo05.java` | Seção 20.5 — Arquivos grandes: leitura e gravação em partes |  |  |
| `exemplo06/` | Seção 20.6 — O formato CSV | CadastroClientes.java, Cliente.java, Principal.java |  |
| `trechos/Trecho02.java` | Seção 20.7 — Corrigindo um cadastro em arquivo |  | fora do projeto |
| `exemplo07/` | Seção 20.7 — Corrigindo um cadastro em arquivo | Principal.java, Usuario.java |  |
| `Questao1.java` | Gabarito, Questão 1 |  | pede dados ao usuário |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `Questao5.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só (formato compacto) ficam no pacote padrão: `src/main/java/ExemploNN.java`.
- Programas com várias classes ficam cada um no seu pacote: `src/main/java/exemploNN/`. No livro, a linha `package` foi omitida; aqui ela aparece no início de cada arquivo.
- As respostas dos exercícios são os arquivos e pacotes `QuestaoK` / `questaoK`.
- `erros-de-compilacao/` e `trechos/` ficam fora do projeto de propósito: o NetBeans não compila essas pastas, e assim os erros mostrados no livro não atrapalham os outros exemplos.
- Cada arquivo começa com um comentário que diz a seção do livro. Por isso, os números de linha nas mensagens de erro podem ser diferentes dos mostrados no livro.
