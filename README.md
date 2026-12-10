# Campo Minado em Java

Jogo de Campo Minado para o terminal, desenvolvido como atividade de um módulo do curso de Java da Udemy [Java COMPLETO: Do Zero ao Profissional + Projetos!](https://www.udemy.com/course/fundamentos-de-programacao-com-java/).

O projeto pratica orientação a objetos, coleções, Streams, exceções personalizadas, recursão e testes unitários com JUnit.

## Como jogar

O tabuleiro tem **6 linhas, 6 colunas e 6 minas**, sorteadas a cada partida. Para vencer, abra todos os campos seguros e marque todas as minas. Abrir um campo minado encerra a rodada com derrota.

1. Digite as coordenadas no formato `linha,coluna`, com valores de `0` a `5`. Por exemplo, `2,3` seleciona a linha 2 e a coluna 3.
2. Digite `1` para abrir o campo ou `2` para marcar ou desmarcar.
3. Quando a rodada terminar, pressione Enter para jogar novamente ou digite `n` para encerrar. Durante a partida, digite `sair` no pedido de coordenadas ou de ação para fechar o jogo.

| Símbolo | Significado |
| --- | --- |
| `?` | Campo fechado |
| `x` | Campo marcado |
| `*` | Mina revelada |
| Número | Quantidade de minas nos campos vizinhos, incluindo as diagonais |
| Espaço em branco | Campo aberto sem minas vizinhas |

Ao abrir um campo sem minas vizinhas, o jogo também abre os vizinhos que estiverem fechados e sem marcação. A abertura se propaga pelas áreas seguras.

## Como executar

Instale o **JDK 17 ou superior** para executar o jogo e os testes. Os comandos funcionam no PowerShell e em shells como Bash. A compilação é feita diretamente com o `javac`.

Clone o repositório e entre na pasta do projeto.

```sh
git clone https://github.com/Matheus-fsb/campo-minado-java.git
cd campo-minado-java
```

Compile e execute a aplicação a partir da raiz do projeto.

```sh
javac -encoding UTF-8 -d out -sourcepath src src/Aplicacao.java
java -cp out Aplicacao
```

## Como rodar os testes

O JAR do JUnit Platform Console Standalone já está em `lib/`. A suíte verifica a associação de vizinhos, a marcação, a abertura de campos, a explosão e a abertura recursiva.

A partir da raiz do projeto, compile o código e os testes e execute a suíte.

```sh
javac -encoding UTF-8 -d out -cp lib/junit-platform-console-standalone-6.1.3.jar -sourcepath src src/Aplicacao.java test/modelo/CampoTeste.java
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute --class-path out --select-class modelo.CampoTeste
```

## Estrutura do projeto

| Caminho | Responsabilidade |
| --- | --- |
| [src/Aplicacao.java](src/Aplicacao.java) | Ponto de entrada e configuração do tabuleiro inicial |
| [src/modelo/](src/modelo/) | Estado dos campos, vizinhança, distribuição das minas e regras de vitória |
| [src/visao/](src/visao/) | Exibição do tabuleiro e leitura dos comandos no terminal |
| [src/excecao/](src/excecao/) | Exceções usadas para sinalizar explosão ou saída |
| [test/modelo/](test/modelo/) | Testes unitários da classe `Campo` |
| [lib/](lib/) | Dependência usada para compilar e executar a suíte de testes |
| [.vscode/settings.json](.vscode/settings.json) | Configuração das pastas de código no VS Code |
