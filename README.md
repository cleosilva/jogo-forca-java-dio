# Jogo da Forca em Java (Console)
## Descrição do Projeto
Este projeto é uma implementação do clássico jogo da forca utilizando a linguagem Java, com foco na aplicação dos conceitos de Programação Orientada a Objetos (POO). O jogo é executado no console e permite ao usuário interagir por meio de menus e entradas de dados, tentando adivinhar uma palavra oculta letra a letra antes de esgotar suas tentativas.

A palavra oculta é escolhida aleatoriamente a partir de uma lista pré-definida, tornando cada partida diferente.

## Funcionalidades
* Palavra secreta selecionada aleatoriamente de uma lista.

* Controle das tentativas do jogador (máximo de 6 erros).

* Exibição da palavra com letras já adivinhadas e espaços para letras ainda ocultas.

* Exibição de letras já chutadas pelo jogador.

* Representação gráfica simplificada da forca em texto, atualizada a cada erro.

* Menu interativo para iniciar o jogo ou sair.

* Tratamento básico de entradas e repetição de letras.

## Tecnologias Utilizadas
* Java SE (8 ou superior)
* Conceitos de Programação Orientada a Objetos (POO)
* Entrada e saída via console com Scanner

## Estrutura do Projeto
* Main.java — Classe principal que controla o fluxo do jogo e interação com o usuário.
* Forca.java — Classe que contém a lógica do jogo, controle de tentativas e verificação de vitória ou derrota.
* InterfaceTexto.java — Classe responsável pela interface textual com o usuário, menus e exibição da forca.

## Como Executar
* Tenha o JDK instalado (Java 8 ou superior).
* Faça o download dos arquivos .java.

1. Compile as classes:

```bash
javac *.java
````
E
2. Execute o programa:

```bash
java Main
```

3. Como Jogar
* No menu, escolha “1 - Jogar” para começar uma nova partida.
* Você terá até 6 tentativas para adivinhar a palavra oculta.
* Digite uma letra por vez e tente descobrir a palavra antes de esgotar as tentativas.
* Se errar, a forca será desenhada progressivamente.
* Se adivinhar todas as letras, você vence!

4. Exemplo de Execução
````yaml
===== Jogo da Forca =====
1 - Jogar
2 - Sair
Escolha uma opção: 1

Palavra: _ _ _ _ _ _ _ _ _ _
Tentativas restantes: 6
Letras usadas:

Digite uma letra: a
Letra correta!

Palavra: _ _ o _ _ _ a _ _ _
Tentativas restantes: 6
Letras usadas: a
````

## Possíveis Melhorias Futuras
* Carregar palavras de arquivos externos para facilitar a manutenção.
* Implementar níveis de dificuldade.
* Melhorar tratamento de entradas inválidas.
* Criar interface gráfica com Swing ou JavaFX.
* Salvar estatísticas de jogos.

Autor
Cleo Silva