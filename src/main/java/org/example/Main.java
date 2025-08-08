package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InterfaceTexto interfaceTexto = new InterfaceTexto();

        boolean executando = true;
        while (executando) {
            interfaceTexto.mostrarMenu();
            int opcao = interfaceTexto.lerOpcao();
            switch (opcao) {
                case 1:
                    jogar(interfaceTexto);
                    break;
                case 2:
                    interfaceTexto.mostrarMensagem("Saindo do jogo. Até a próxima!");
                    executando = false;
                    break;
                default:
                    interfaceTexto.mostrarMensagem("Opção inválida!");
                    break;
            }
        }
    }
    private static void jogar(InterfaceTexto interfaceTexto) {
        // Palavra fixa para teste, pode ser alterada para escolher aleatória
        String[] palavras = {
                "programacao", "java", "computador", "desenvolvedor",
                "teclado", "mouse", "internet", "codigo", "sistema", "algoritmo"
        };;
        Random random = new Random();
        String palavra = palavras[random.nextInt(palavras.length)];
        int maxTentativas = 6;
        Forca jogo = new Forca(palavra, maxTentativas);

        while (!jogo.venceu() && !jogo.perdeu()) {
            interfaceTexto.mostrarEstadoJogo(jogo);
            char letra = interfaceTexto.lerLetra();

            boolean correta = jogo.chutarLetra(letra);
            if (correta) {
                interfaceTexto.mostrarMensagem("Letra correta!");
            } else {
                interfaceTexto.mostrarMensagem("Letra incorreta!");
            }
        }

        if (jogo.venceu()) {
            interfaceTexto.mostrarMensagem("Parabéns! Você venceu! Palavra: " + jogo.getPalavraSecreta());
        } else {
            interfaceTexto.mostrarMensagem("Você perdeu! Palavra correta: " + jogo.getPalavraSecreta());
        }
    }
}