package com.devops.tp;

/**
 * Classe utilitaire
 */
public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        System.out.println("2 + 3 = " + calc.additionner(2, 3));
    }
}
