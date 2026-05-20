package Teste;

import Calculadora.Calculadora;

public class Teste01 {
    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        int a = 1;
        int b = 2;
        calculadora.alteraDoisNumeros(a,b);
        System.out.println("\nDentro de Teste01");
        System.out.println(a);
        System.out.println(b);
    }
}
