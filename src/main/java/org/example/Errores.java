package org.example;

public class Errores {
    public void ejercicio1() {
        int numerador = 10;
        int denominador = 0;

        try {
            int resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: no es posible dividir entre 0");
        }
    }


}
