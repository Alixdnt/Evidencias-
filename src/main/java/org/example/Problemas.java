package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

//Problemas de la Clase 1 de JAVA//

public class Problemas {
    public void ejercicio1() {
    }

    public void ejercicio2() {
        int s, n;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        n = entrada.nextInt();

        s = (n * (n + 1)) / 2;
        System.out.println("El resultado es: " + s);
    }

    public void ejercicio3(int variable) {
        int hora = 3600;
        int minuto = 60;

        int horasTotales = variable / hora;
        int minutosTotales = variable / minuto;

        System.out.println("Minutos: " + minutosTotales);
        System.out.println("Horas: " + horasTotales);
        System.out.println("Segundos: " + variable);
    }

    public Double ejercicio4(int variable) {
        Double area;
        area = 3.14 * (variable ^ 2);
        return area;
    }

// Problemas adicionales de la Clase 1 de JAVA//

//Ejercicio adicional 1//

    public void ejercicioadicional1() {

        int n1, n2, n3, n4, n5;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese el primer numero:");
        n1 = entrada.nextInt();
        System.out.println("Ingrese el segundo numero:");
        n2 = entrada.nextInt();
        System.out.println("Ingrese el tercer numero:");
        n3 = entrada.nextInt();
        System.out.println("Ingrese el cuarto numero:");
        n4 = entrada.nextInt();
        System.out.println("Ingrese el quinto numero:");
        n5 = entrada.nextInt();

        System.out.println("Orden inverso:");
        System.out.println(n5);
        System.out.println(n4);
        System.out.println(n3);
        System.out.println(n2);
        System.out.println(n1);

    }

//Ejercicio adicional 2//

    public void ejercicioadicional2() {

        double soles;
        double dolares;
        double euros;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese el monto en soles:");
        soles = entrada.nextDouble();

        dolares = soles / 3.60;
        euros = soles / 4.10;

        System.out.println("Monto en dolares: " + dolares);
        System.out.println("Monto en euros: " + euros);

    }

//Ejercicio adicional 3//

    public void ejercicioadicional3() {

        int numero1;
        int numero2;
        int cociente;
        int residuo;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese el primer numero:");
        numero1 = entrada.nextInt();

        System.out.println("Ingrese el segundo numero:");
        numero2 = entrada.nextInt();

        cociente = numero1 / numero2;
        residuo = numero1 % numero2;

        System.out.println("Cociente: " + cociente);
        System.out.println("Residuo: " + residuo);

    }

//Ejercicio adicional 4//

    public void ejercicioadicional4() {

        double n1;
        double n2;
        double n3;
        double n4;
        double suma;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese el primer numero:");
        n1 = entrada.nextDouble();
        System.out.println("Ingrese el segundo numero:");
        n2 = entrada.nextDouble();
        System.out.println("Ingrese el tercer numero:");
        n3 = entrada.nextDouble();
        System.out.println("Ingrese el cuarto numero:");
        n4 = entrada.nextDouble();

        suma = n1 + n2 + n3 + n4;

        System.out.println("Porcentaje del primer numero: " + (n1 * 100) / suma + "%");
        System.out.println("Porcentaje del segundo numero: " + (n2 * 100) / suma + "%");
        System.out.println("Porcentaje del tercer numero: " + (n3 * 100) / suma + "%");
        System.out.println("Porcentaje del cuarto numero: " + (n4 * 100) / suma + "%");

    }
}



