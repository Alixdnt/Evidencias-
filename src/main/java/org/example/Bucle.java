package org.example;

import java.util.Scanner;

//Ejercicios de Bucle de la Clase 2 de JAVA//

public class Bucle{
    public void ejercicios1() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingresar el numero natural positivo");

        int valor1 = teclado.nextInt();
        int contador = 1;
        int acumulador = 0;
        while (contador <= valor1) {
            acumulador = acumulador + contador;
            contador = contador + 1;
        }
        System.out.println("Suma " + acumulador);
    }

    public void ejercicio1_2() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingresar el numero natural positivo");

        int valor1 = teclado.nextInt();
        int acumulador = 0;
        for (int i = 0; i <= valor1; i++) {
            acumulador = acumulador + i;
        }
        System.out.println("suma : " + acumulador);
    }

    public void ejercicios2() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingresar primer numero \n");
        int number1 = teclado.nextInt();
        System.out.println("Ingresar segundo numero \n");
        int number2 = teclado.nextInt();
        int i = number1 + 1;
        int cont = 0;
        while (i <= number2) {
            i = i + 1;
            cont++;
        }
        System.out.println("Cantidad de numero enteros" + cont);
    }

    public void ejercicio2_1() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingresar primer numero \n");
        int number1 = teclado.nextInt();
        System.out.println("Ingresar segundo numero \n");
        int number2 = teclado.nextInt();
        int cont = 0;
        for (int i = number1 + 1; i <= number2; i++) {
            cont++;
        }
        System.out.println("resultado " + cont);
    }

//Ejercicios para la casa de Bucles de la Clase 2 de JAVA//

    public void ejercicioWhileFor1() {
        int numero;
        int factorial = 1;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese un numero:");
        numero = teclado.nextInt();

        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
        }

        System.out.println("Factorial: " + factorial);
    }

    public void ejercicioWhileFor2() {

        int inicio;
        int fin;
        int pares = 0;
        int impares = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese el numero inicial:");
        inicio = teclado.nextInt();

        System.out.println("Ingrese el numero final:");
        fin = teclado.nextInt();

        while (inicio <= fin) {

            if (inicio % 5 != 0) {

                if (inicio % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }

            }

            inicio++;

        }

        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);

    }

    public void ejercicioWhileFor3() {

        int numero;
        int suma = 0;
        int producto = 1;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese un numero:");
        numero = teclado.nextInt();

        for (int i = 1; i <= numero; i++) {

            if (i % 3 == 0) {

                suma = suma + i;
                producto = producto * i;

            }

        }

        System.out.println("Suma: " + suma);
        System.out.println("Producto: " + producto);

    }

    public void ejercicioWhileFor4() {

        int numero;
        int cantidad = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese un numero:");
        numero = teclado.nextInt();

        while (numero > 0) {

            if (numero % 10 == 0) {
                cantidad++;
            }

            numero = numero / 10;

        }

        System.out.println("Cantidad de ceros: " + cantidad);

    }
}