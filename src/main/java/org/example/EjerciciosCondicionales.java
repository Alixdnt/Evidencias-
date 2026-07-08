package org.example;

import java.util.Scanner;

//Ejercicios Condicionales de la Clase 2 de JAVA//

public class EjerciciosCondicionales {
    public static class Variable{
        public void ejerciciocondicionales1(){
            Scanner teclado = new Scanner(System.in);
            System.out.println("ingresar un numero");
            int valor = teclado.nextInt();
            if (valor>0){
                System.out.println("es positivo");
            } if (valor<0) {
                System.out.println("es negativo");
            }  if (valor==0) {
                System.out.println("es neutro");
            }
        }
        public void ejerciciocondicionales2(){
            Scanner teclado2 = new Scanner(System.in);
            String valor = teclado2.next();

            if (valor.equals("A")){
                System.out.println("es una vocal");
            }else if (valor.equals("3")){
                System.out.println("es un numero");
            }else if (valor.contains("d")){
                System.out.println("tiene una d");
            }
        }
        public void ejercicioscondicionales3(){
            Scanner teclado = new Scanner(System.in);
            System.out.println("ingresar un numero");
            int valor = teclado.nextInt();

            int multiplo1 = valor%5;
            int multiplo2 = valor%3;
            if (multiplo1==0 && multiplo2==0){
                System.out.println("es multiplo de ambos");
            } else if (multiplo2==0){
                System.out.println("es multiplo de 3");
            } else if (multiplo1==0) {
                System.out.println("es multiplo de 5");
            } else {
                System.out.println("no es multiplo de ninguno");
            }
        }
        public void ejerciciocondicionales4(){
            Scanner teclado = new Scanner(System.in);
            System.out.println("ingresar primer numero");
            int valor1 = teclado.nextInt();
            System.out.println("ingresar segundo numero");
            int valor2 = teclado.nextInt();
            System.out.println("ingresar tercer numero");
            int valor3 = teclado.nextInt();

            if (valor1>valor2 && valor1>valor3){
                System.out.println("el numero mayor es: "+ valor1);
            }else if (valor2>valor1 && valor2>valor3){
                System.out.println("el numero mayor es: "+ valor2);
            }else if (valor3>valor1 && valor3>valor2){
                System.out.println("el numero mayor es: "+ valor3);
            }else {
                System.out.println("error");
            }
        }
    }

}

//Ejercicios Condicional Adicionales de la Clase 2 de JAVA//

public void ejerciciocondicionales5(){

    Scanner teclado = new Scanner(System.in);

    System.out.println("Ingrese la edad:");
    int edad = teclado.nextInt();

    if(edad >= 18){

        System.out.println("Es mayor de edad");

    }else{

        System.out.println("Es menor de edad");

    }

}

public void ejerciciocondicionales6(){

    Scanner teclado = new Scanner(System.in);

    System.out.println("Ingrese un numero:");
    int numero = teclado.nextInt();

    if(numero > 0){

        System.out.println("El doble es: " + (numero * 2));

    }else if(numero < 0){

        System.out.println("El triple es: " + (numero * 3));

    }else{

        System.out.println("Resultado: 0");

    }

}

public void ejerciciocondicionales7(){

    Scanner teclado = new Scanner(System.in);

    System.out.println("Ingrese el primer numero:");
    int a = teclado.nextInt();

    System.out.println("Ingrese el segundo numero:");
    int b = teclado.nextInt();

    System.out.println("Ingrese el tercer numero:");
    int c = teclado.nextInt();

    if(a >= b && b >= c){

        System.out.println("Ascendente: " + c + " " + b + " " + a);
        System.out.println("Descendente: " + a + " " + b + " " + c);

    }else if(a >= c && c >= b){

        System.out.println("Ascendente: " + b + " " + c + " " + a);
        System.out.println("Descendente: " + a + " " + c + " " + b);

    }else if(b >= a && a >= c){

        System.out.println("Ascendente: " + c + " " + a + " " + b);
        System.out.println("Descendente: " + b + " " + a + " " + c);

    }else if(b >= c && c >= a){

        System.out.println("Ascendente: " + a + " " + c + " " + b);
        System.out.println("Descendente: " + b + " " + c + " " + a);

    }else if(c >= a && a >= b){

        System.out.println("Ascendente: " + b + " " + a + " " + c);
        System.out.println("Descendente: " + c + " " + a + " " + b);

    }else{

        System.out.println("Ascendente: " + a + " " + b + " " + c);
        System.out.println("Descendente: " + c + " " + b + " " + a);

    }

}





