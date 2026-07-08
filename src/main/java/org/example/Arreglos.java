package org.example;

import java.util.Scanner;

//Ejercicios de Arreglos de la Clase 3 de JAVA--GIT //
public class Arreglos {
        public void ejercicioOne(){
            int suma =0;
            int number[]= new int[5];
            Scanner tecla = new Scanner(System.in);
            System.out.printf("Numero 1: ");
            number[0] = tecla.nextInt();
            System.out.printf("Numero 2: ");
            number[1] = tecla.nextInt();
            System.out.printf("Numero 3: ");
            number[2] = tecla.nextInt();
            System.out.printf("Numero 4: ");
            number[3] = tecla.nextInt();
            System.out.printf("Numero 5: ");
            number[4] = tecla.nextInt();
            for (int i = 0; i <5; i++) {
                suma = suma+ number[i];
            }
            System.out.println("suma "+suma);
        }
        public void ejercicioTwo(){
            int mayor = 0;
            int number[]= new int[5];
            Scanner tecla = new Scanner(System.in);
            System.out.printf("Numero 1: ");
            number[0] = tecla.nextInt();
            System.out.printf("Numero 2: ");
            number[1] = tecla.nextInt();
            System.out.printf("Numero 3: ");
            number[2] = tecla.nextInt();
            System.out.printf("Numero 4: ");
            number[3] = tecla.nextInt();
            System.out.printf("Numero 5: ");
            number[4] = tecla.nextInt();
            for (int i = 0; i < 5; i++) {
                if (number[i]>mayor){
                    mayor=number[i];
                }
            }
            System.out.println("mayor acumuado "+ mayor);
        }

    public void ejercicioThree(){

        int primo = 0;
        int divisor = 0;

        int number[] = new int[5];

        Scanner tecla = new Scanner(System.in);

        System.out.printf("Numero 1: ");
        number[0] = tecla.nextInt();

        System.out.printf("Numero 2: ");
        number[1] = tecla.nextInt();

        System.out.printf("Numero 3: ");
        number[2] = tecla.nextInt();

        System.out.printf("Numero 4: ");
        number[3] = tecla.nextInt();

        System.out.printf("Numero 5: ");
        number[4] = tecla.nextInt();

        for (int i = 0; i < 5; i++) {

            divisor = 0;

            for (int j = 1; j <= number[i]; j++) {
                if (number[i] % j == 0) {
                    divisor++;
                }

            }

            if (divisor == 2) {
                primo++;
            }

        }
        System.out.println("Cantidad de numeros primos: " + primo);

    }
        public void ejercicioFour(){
            int nb = 0, proces = -1;
            int number[]= new int[7];
            Scanner tecla = new Scanner(System.in);
            System.out.printf("Numero 1: ");
            number[0] = tecla.nextInt();
            System.out.printf("Numero 2: ");
            number[1] = tecla.nextInt();
            System.out.printf("Numero 3: ");
            number[2] = tecla.nextInt();
            System.out.printf("Numero 4: ");
            number[3] = tecla.nextInt();
            System.out.printf("Numero 5: ");
            number[4] = tecla.nextInt();
            System.out.printf("Numero 6: ");
            number[5] = tecla.nextInt();
            System.out.printf("Numero 7: ");
            number[6] = tecla.nextInt();

            System.out.println("NUMERO A BUSCAR ");
            nb=tecla.nextInt();
            String result = "NO EXISTE";

            for (int i = 0; i <=number.length -1; i++) {
                if (number[i]==nb){
                    result="EXISTE";
                    proces=i;
                    break;
                }
            }
            System.out.println("RESPUESTA "+ result);
            System.out.println("POSICCION "+ proces);
        }
//Ejercicios de Arreglos para la casa de la Clase 3 de JAVA//

        public void ejercicioFive(){

            int suma = 0;
            double promedio = 0;

            int number[] = new int[4];

            Scanner tecla = new Scanner(System.in);

            System.out.println("Numero 1: ");
            number[0] = tecla.nextInt();

            System.out.println("Numero 2: ");
            number[1] = tecla.nextInt();

            System.out.println("Numero 3: ");
            number[2] = tecla.nextInt();

            System.out.println("Numero 4: ");
            number[3] = tecla.nextInt();

            for (int i = 0; i < 4; i++) {
                suma = suma + number[i];
            }

            promedio = suma / 4.0;

            System.out.println("Suma: " + suma);
            System.out.println("Promedio: " + promedio);

        }

        public void ejercicioSix(){

            int mayor;
            int menor;

            int number[] = new int[4];

            Scanner tecla = new Scanner(System.in);

            System.out.println("Numero 1: ");
            number[0] = tecla.nextInt();

            System.out.println("Numero 2: ");
            number[1] = tecla.nextInt();

            System.out.println("Numero 3: ");
            number[2] = tecla.nextInt();

            System.out.println("Numero 4: ");
            number[3] = tecla.nextInt();

            mayor = number[0];
            menor = number[0];

            for (int i = 0; i < 4; i++) {

                if (number[i] > mayor){
                    mayor = number[i];
                }

                if (number[i] < menor){
                    menor = number[i];
                }

            }

            System.out.println("Numero mayor: " + mayor);
            System.out.println("Numero menor: " + menor);

        }

        public void ejercicioSeven(){

            int cantidad = 0;
            int n;

            int number[] = new int[6];

            Scanner tecla = new Scanner(System.in);

            System.out.println("Numero 1: ");
            number[0] = tecla.nextInt();

            System.out.println("Numero 2: ");
            number[1] = tecla.nextInt();

            System.out.println("Numero 3: ");
            number[2] = tecla.nextInt();

            System.out.println("Numero 4: ");
            number[3] = tecla.nextInt();

            System.out.println("Numero 5: ");
            number[4] = tecla.nextInt();

            System.out.println("Numero 6: ");
            number[5] = tecla.nextInt();

            System.out.println("Ingrese el numero N:");
            n = tecla.nextInt();

            for (int i = 0; i < 6; i++) {

                if (number[i] % n == 0){
                    cantidad++;
                }

            }

            System.out.println("Cantidad de multiplos: " + cantidad);
        }
}