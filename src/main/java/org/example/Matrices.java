package org.example;

import java.util.Scanner;

//Ejercicios de Matrices de la Clase 3 de JAVA//
public class Matrices {
    public void resolucion1(){
        int suma = 0;
        int numero[][]= new int[3][2];
        Scanner tecla = new Scanner(System.in);
        System.out.println("NUMERO (0,0): ");
        numero[0][0]= tecla.nextInt();
        System.out.println("NUMERO (0,1): ");
        numero[0][1]= tecla.nextInt();
        System.out.println("NUMERO (1,0): ");
        numero[1][0]= tecla.nextInt();
        System.out.println("NUMERO (1,1): ");
        numero[1][1]= tecla.nextInt();
        System.out.println("NUMERO (2,0): ");
        numero[2][0]= tecla.nextInt();
        System.out.println("NUMERO (2,1): ");
        numero[2][1]= tecla.nextInt();

        for (int i = 0; i <=2 ; i++) {
            for (int j = 0; j <= 1; j++) {
                suma = suma + numero[i][j];
            }
        }
        System.out.println("suma "+suma);
    }
    public void resolucion2(){
        int suma0 = 0,suma1 = 0,suma2 = 0;
        int numero[][]= new int[4][3];
        Scanner tecla = new Scanner(System.in);
        System.out.println("NUMERO (0,0): ");
        numero[0][0]= tecla.nextInt();
        System.out.println("NUMERO (0,1): ");
        numero[0][1]= tecla.nextInt();
        System.out.println("NUMERO (0,2): ");
        numero[0][2]= tecla.nextInt();
        System.out.println("NUMERO (1,0): ");
        numero[1][0]= tecla.nextInt();
        System.out.println("NUMERO (1,1): ");
        numero[1][1]= tecla.nextInt();
        System.out.println("NUMERO (1,2): ");
        numero[1][2]= tecla.nextInt();
        System.out.println("NUMERO (2,0): ");
        numero[2][0]= tecla.nextInt();
        System.out.println("NUMERO (2,1): ");
        numero[2][1]= tecla.nextInt();
        System.out.println("NUMERO (2,1): ");
        numero[2][2]= tecla.nextInt();
        System.out.println("NUMERO (3,0): ");
        numero[3][0]= tecla.nextInt();
        System.out.println("NUMERO (3,1): ");
        numero[3][1]= tecla.nextInt();
        System.out.println("NUMERO (3,2): ");
        numero[3][2]= tecla.nextInt();

        for (int i = 0; i <=3 ; i++) {
            suma0= suma0+ numero[i][0];
            suma1= suma1+ numero[i][1];
            suma2= suma2+ numero[i][2];
        }
        System.out.println("suma columna 0 "+ suma0);
        System.out.println("suma columna 1 "+ suma1);
        System.out.println("suma columna 2 "+ suma2);
    }
    public void resolucion3(){
        int pares = 0, impares = 0;
        int numero[][]= new int[3][2];
        Scanner tecla = new Scanner(System.in);
        System.out.println("NUMERO (0,0): ");
        numero[0][0]= tecla.nextInt();
        System.out.println("NUMERO (0,1): ");
        numero[0][1]= tecla.nextInt();
        System.out.println("NUMERO (1,0): ");
        numero[1][0]= tecla.nextInt();
        System.out.println("NUMERO (1,1): ");
        numero[1][1]= tecla.nextInt();
        System.out.println("NUMERO (2,0): ");
        numero[2][0]= tecla.nextInt();
        System.out.println("NUMERO (2,1): ");
        numero[2][1]= tecla.nextInt();
        for (int i = 0; i <=2; i++) {
            for (int j = 0; j <= 1; j++) {
                if (numero[i][j]%2==0){
                    pares=pares+1;
                }else {
                    impares= impares+1;
                }
            }
        }
        System.out.println("pares "+ pares);
        System.out.println("impares "+impares);
    }
}

//Ejercicios de Matrices para la casa de la Clase 3 de JAVA//

        public void resolucion4(){
            int suma = 0;
            double promedio = 0;

            int numero[][] = new int[3][2];

            Scanner tecla = new Scanner(System.in);

            System.out.println("NUMERO (0,0): ");
            numero[0][0] = tecla.nextInt();
            System.out.println("NUMERO (0,1): ");
            numero[0][1] = tecla.nextInt();
            System.out.println("NUMERO (1,0): ");
            numero[1][0] = tecla.nextInt();
            System.out.println("NUMERO (1,1): ");
            numero[1][1] = tecla.nextInt();
            System.out.println("NUMERO (2,0): ");
            numero[2][0] = tecla.nextInt();
            System.out.println("NUMERO (2,1): ");
            numero[2][1] = tecla.nextInt();

            for (int i = 0; i <= 2; i++) {
                for (int j = 0; j <= 1; j++) {
                    suma = suma + numero[i][j];
                }
            }

            promedio = suma / 6.0;

            System.out.println("PROMEDIO " + promedio);
        }

        public void resolucion5(){
            int suma = 0;
            int k;

            int numero[][] = new int[2][3];

            Scanner tecla = new Scanner(System.in);

            System.out.println("NUMERO (0,0): ");
            numero[0][0] = tecla.nextInt();
            System.out.println("NUMERO (0,1): ");
            numero[0][1] = tecla.nextInt();
            System.out.println("NUMERO (0,2): ");
            numero[0][2] = tecla.nextInt();
            System.out.println("NUMERO (1,0): ");
            numero[1][0] = tecla.nextInt();
            System.out.println("NUMERO (1,1): ");
            numero[1][1] = tecla.nextInt();
            System.out.println("NUMERO (1,2): ");
            numero[1][2] = tecla.nextInt();

            System.out.println("INGRESE EL VALOR K:");
            k = tecla.nextInt();

            for (int i = 0; i <= 1; i++) {
                for (int j = 0; j <= 2; j++) {

                    numero[i][j] = numero[i][j] * k;
                    suma = suma + numero[i][j];

                }
            }

            System.out.println("SUMA " + suma);
        }

        public void resolucion6(){

            int matrizA[][] = new int[2][2];
            int matrizB[][] = new int[2][2];
            int matrizC[][] = new int[2][2];

            Scanner tecla = new Scanner(System.in);

            System.out.println("MATRIZ A");

            System.out.println("NUMERO (0,0): ");
            matrizA[0][0] = tecla.nextInt();
            System.out.println("NUMERO (0,1): ");
            matrizA[0][1] = tecla.nextInt();
            System.out.println("NUMERO (1,0): ");
            matrizA[1][0] = tecla.nextInt();
            System.out.println("NUMERO (1,1): ");
            matrizA[1][1] = tecla.nextInt();

            System.out.println("MATRIZ B");

            System.out.println("NUMERO (0,0): ");
            matrizB[0][0] = tecla.nextInt();
            System.out.println("NUMERO (0,1): ");
            matrizB[0][1] = tecla.nextInt();
            System.out.println("NUMERO (1,0): ");
            matrizB[1][0] = tecla.nextInt();
            System.out.println("NUMERO (1,1): ");
            matrizB[1][1] = tecla.nextInt();

            for (int i = 0; i <= 1; i++) {
                for (int j = 0; j <= 1; j++) {

                    matrizC[i][j] = matrizA[i][j] + matrizB[i][j];

                }
            }

            System.out.println("MATRIZ C");

            for (int i = 0; i <= 1; i++) {
                for (int j = 0; j <= 1; j++) {

                    System.out.print(matrizC[i][j] + " ");

                }
                System.out.println();
            }

        }

        public void resolucion7(){

            int mayor0;
            int mayor1;
            int mayor2;

            int numero[][] = new int[4][3];

            Scanner tecla = new Scanner(System.in);

            System.out.println("NUMERO (0,0): ");
            numero[0][0] = tecla.nextInt();
            System.out.println("NUMERO (0,1): ");
            numero[0][1] = tecla.nextInt();
            System.out.println("NUMERO (0,2): ");
            numero[0][2] = tecla.nextInt();
            System.out.println("NUMERO (1,0): ");
            numero[1][0] = tecla.nextInt();
            System.out.println("NUMERO (1,1): ");
            numero[1][1] = tecla.nextInt();
            System.out.println("NUMERO (1,2): ");
            numero[1][2] = tecla.nextInt();
            System.out.println("NUMERO (2,0): ");
            numero[2][0] = tecla.nextInt();
            System.out.println("NUMERO (2,1): ");
            numero[2][1] = tecla.nextInt();
            System.out.println("NUMERO (2,2): ");
            numero[2][2] = tecla.nextInt();
            System.out.println("NUMERO (3,0): ");
            numero[3][0] = tecla.nextInt();
            System.out.println("NUMERO (3,1): ");
            numero[3][1] = tecla.nextInt();
            System.out.println("NUMERO (3,2): ");
            numero[3][2] = tecla.nextInt();

            mayor0 = numero[0][0];
            mayor1 = numero[0][1];
            mayor2 = numero[0][2];

            for (int i = 0; i <= 3; i++) {

                if (numero[i][0] > mayor0){
                    mayor0 = numero[i][0];
                }

                if (numero[i][1] > mayor1){
                    mayor1 = numero[i][1];
                }

                if (numero[i][2] > mayor2){
                    mayor2 = numero[i][2];
                }

            }

            System.out.println("MAYOR COLUMNA 0: " + mayor0);
            System.out.println("MAYOR COLUMNA 1: " + mayor1);
            System.out.println("MAYOR COLUMNA 2: " + mayor2);

        }


