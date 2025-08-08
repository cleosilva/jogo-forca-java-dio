package org.example;

import java.util.HashSet;
import java.util.Set;

public class Forca {
    private String palavraSecreta;
    private Set<Character> letrasUsadas;
    private int tentativasRestantes;

    public Forca(String palavraSecreta, int maxTentativas) {
        this.palavraSecreta = palavraSecreta.toLowerCase();
        this.tentativasRestantes = maxTentativas;
        this.letrasUsadas = new HashSet<>();
    }

    public boolean chutarLetra(char letra) {
        letra = Character.toLowerCase(letra);
        if(letrasUsadas.contains(letra)) {
            return false; // letra já usada
        }
        letrasUsadas.add(letra);

        if(!palavraSecreta.contains(Character.toString(letra))) {
            tentativasRestantes--;
            return false; // letra errada
        }
        return true; // letra correta
    }

    public boolean venceu() {
        for(char c : palavraSecreta.toCharArray()) {
            if(!letrasUsadas.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean perdeu() {
        return tentativasRestantes <= 0;
    }

    public String getPalavraEscondida() {
        StringBuilder sb = new StringBuilder();
        for(char c : palavraSecreta.toCharArray()) {
            if(letrasUsadas.contains(c)) {
                sb.append(c).append(" ");
            } else {
                sb.append("_ ");
            }
        }
        return sb.toString();
    }

    public int getTentativasRestantes() {
        return tentativasRestantes;
    }

    public Set<Character> getLetrasUsadas() {
        return letrasUsadas;
    }

    public String getPalavraSecreta() {
        return palavraSecreta;
    }
}
