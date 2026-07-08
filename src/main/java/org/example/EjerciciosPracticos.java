package org.example;

import java.util.Scanner;

//Ejercicios Practicos de la Clase 2 de JAVA//

public class EjerciciosPracticos {
    public void ejerciciosPracticos1(){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingresar edad");
        int edad = teclado.nextInt();

        if (edad >= 18){
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("Es menor de edad");
        }
    }
    public void ejerciciosPracticos2(){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingresar un numero");
        int valor = teclado.nextInt();

        if (valor > 0){
            System.out.println("El doble es: " + (valor * 2));
        } else if (valor < 0){
            System.out.println("El triple es: " + (valor * 3));
        } else {
            System.out.println("0");
        }
    }
    public void ejerciciosPracticos3(){
        Scanner teclado = new Scanner(System.in);
        int valor = teclado.nextInt();

        int multiplo1 = valor%5;
        int multiplo2 = valor%3;

        if (multiplo1==0 && multiplo2==0){
            System.out.println("es multiplo de ambos");
        } else if (multiplo2==0){
            System.out.println("es multiplo de 3");
        } else if (multiplo1==0){
            System.out.println("es multiplo de 5");
        } else {
        System.out.println("no es multiplo de ninguno");
    }
    }

    public void ejerciciosPracticos4() {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingresar primer numero");
        int valor1 = teclado.nextInt();

        System.out.println("Ingresar segundo numero");
        int valor2 = teclado.nextInt();

        System.out.println("Ingresar tercer numero");
        int valor3 = teclado.nextInt();

        if (valor1 > valor2 && valor1 > valor3) {
            System.out.println("El numero mayor es: " + valor1);

        } else if (valor2 > valor1 && valor2 > valor3) {
            System.out.println("El numero mayor es: " + valor2);

        } else if (valor3 > valor1 && valor3 > valor2) {
            System.out.println("El numero mayor es: " + valor3);

        } else {
            System.out.println("Hay numeros iguales.");
        }
    }
}


