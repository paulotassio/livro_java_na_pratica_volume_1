# Java na prática — códigos do livro

Programas, exemplos e respostas dos exercícios do livro **Java na prática**, de **P. T. L. Melo**.

| Pasta | Volume |
|---|---|
| [`volume1/`](volume1/) | *Java na prática — Fundamentos e orientação a objetos* (Volume 1) |

O Volume 2 (*Interfaces gráficas, banco de dados e rede*) será acrescentado a este repositório quando for publicado.

## O que você precisa

- **JDK 25** (ou mais recente). O livro usa o Eclipse Temurin 25, gratuito: [adoptium.net](https://adoptium.net).
- **Apache NetBeans 28** (ou mais recente): [netbeans.apache.org](https://netbeans.apache.org).
- Internet na primeira vez que abrir um projeto: o NetBeans baixa alguns componentes do Maven.

O Capítulo 2 do livro explica a instalação passo a passo.

## Como baixar

1. Nesta página, clique no botão verde **Code** e depois em **Download ZIP**.
2. Descompacte o arquivo numa pasta do seu computador (por exemplo, `Documentos\JavaNaPratica`).

## Como abrir no NetBeans

Cada capítulo é um **projeto do NetBeans** (Maven), com o nome `capituloNN`:

1. No NetBeans, clique em **File → Open Project**.
2. Entre na pasta `volume1` e escolha a pasta do capítulo (por exemplo, `capitulo10`). Para abrir vários de uma vez, segure **Ctrl** e clique em cada um.
3. Clique em **Open Project**.

Para executar um exemplo, abra o arquivo (em **Source Packages**) e use **Run → Run File** (**Shift+F6**). Os projetos já vêm configurados para mostrar os acentos corretamente na janela Output.

## Como os códigos estão organizados

Dentro de cada `capituloNN/`:

| Onde | O que tem |
|---|---|
| `src/main/java/ExemploNN.java` | programas de um arquivo só (formato compacto), na ordem em que aparecem no capítulo |
| `src/main/java/exemploNN/` | programas com várias classes, cada um no seu pacote |
| `src/main/java/QuestaoK.java` e `questaoK/` | respostas dos exercícios (gabarito) |
| `erros-de-compilacao/` | exemplos que **não compilam de propósito**, para estudar as mensagens de erro |
| `trechos/` | trechos de código citados no texto e códigos dos enunciados de exercícios |
| `README.md` | índice: em que seção do livro está cada exemplo |

As pastas `erros-de-compilacao/` e `trechos/` ficam fora de `src/` para que o NetBeans não tente compilá-las: assim, os erros mostrados no livro não atrapalham os outros exemplos do projeto.

Cada arquivo começa com um comentário que diz o capítulo, a seção e os valores digitados no exemplo do livro. No livro, a linha `package` dos programas com várias classes foi omitida; aqui ela aparece. Por causa do comentário e da linha `package`, os números de linha das mensagens de erro podem ser diferentes dos que aparecem no livro.

O Capítulo 1 é teórico e não tem programas.

## Capítulos do Volume 1

| Pasta | Capítulo |
|---|---|
| [`capitulo02`](volume1/capitulo02/) | 2. O ambiente de programação |
| [`capitulo03`](volume1/capitulo03/) | 3. Tipos de dados, variáveis e operadores |
| [`capitulo04`](volume1/capitulo04/) | 4. Entrada e saída de dados |
| [`capitulo05`](volume1/capitulo05/) | 5. Estruturas de decisão |
| [`capitulo06`](volume1/capitulo06/) | 6. Estruturas de repetição |
| [`capitulo07`](volume1/capitulo07/) | 7. Métodos |
| [`capitulo08`](volume1/capitulo08/) | 8. Textos: String e StringBuilder |
| [`capitulo09`](volume1/capitulo09/) | 9. Vetores e matrizes |
| [`capitulo10`](volume1/capitulo10/) | 10. Classes e objetos |
| [`capitulo11`](volume1/capitulo11/) | 11. Encapsulamento e modificadores |
| [`capitulo12`](volume1/capitulo12/) | 12. Construtores e sobrecarga |
| [`capitulo13`](volume1/capitulo13/) | 13. Records e enumerações |
| [`capitulo14`](volume1/capitulo14/) | 14. Herança e a classe Object |
| [`capitulo15`](volume1/capitulo15/) | 15. Polimorfismo e pattern matching |
| [`capitulo16`](volume1/capitulo16/) | 16. Classes abstratas, interfaces e classes seladas |
| [`capitulo17`](volume1/capitulo17/) | 17. Associação, agregação e composição |
| [`capitulo18`](volume1/capitulo18/) | 18. Capturando exceções |
| [`capitulo19`](volume1/capitulo19/) | 19. Lançando e criando exceções |
| [`capitulo20`](volume1/capitulo20/) | 20. Arquivos de texto |
| [`capitulo21`](volume1/capitulo21/) | 21. ArrayList e listas |

## Licença

Os códigos deste repositório estão sob a [licença MIT](LICENSE): você pode copiar, modificar e usar os programas livremente, inclusive em projetos comerciais, mantendo o aviso de direitos autorais. O texto do livro não faz parte desta licença.

Todos os programas foram compilados e executados no Java 25, e as saídas conferidas com as que aparecem no livro.
