package org.example;

import java.util.Scanner;
import java.util.Set;

public class InterfaceTexto {
    private Scanner scanner;

    public InterfaceTexto() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("===== Jogo da Forca =====");
        System.out.println("1 - Jogar");
        System.out.println("2 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public int lerOpcao() {
        return scanner.nextInt();
    }

    public char lerLetra() {
        System.out.print("Digite uma letra: ");
        String linha = scanner.next();
        return linha.charAt(0);
    }

    public void mostrarEstadoJogo(Forca jogo) {
        System.out.println("\nPalavra: " + jogo.getPalavraEscondida());
        System.out.println("Tentativas restantes: " + jogo.getTentativasRestantes());
        System.out.print("Letras usadas: ");
        Set<Character> usadas = jogo.getLetrasUsadas();
        for(char c : usadas) {
            System.out.print(c + " ");
        }
        System.out.println();
        mostrarForca(jogo.getTentativasRestantes());
    }

    public void mostrarMensagem(String msg) {
        System.out.println(msg);
    }

    private void mostrarForca(int tentativas) {
        // Exemplo simples de desenho da forca conforme tentativas
        System.out.println(" +---+");
        System.out.println(" |   |");
        if (tentativas <= 5) System.out.println(" O   |"); else System.out.println("     |");
        if (tentativas <= 4) System.out.print("\\"); else System.out.print(" ");
        if (tentativas <= 3) System.out.print("|"); else System.out.print(" ");
        if (tentativas <= 2) System.out.println("/"); else System.out.println(" ");
        if (tentativas <= 1) System.out.println(" |   |"); else System.out.println("     |");
        if (tentativas == 0) System.out.print("/"); else System.out.print(" ");
        if (tentativas == 0) System.out.println(" \\  |"); else System.out.println("    |");
        System.out.println("     |");
        System.out.println("=========");
    }
}
