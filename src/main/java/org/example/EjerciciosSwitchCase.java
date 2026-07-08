package org.example;

import java.util.Scanner;

//Ejercicios con Switch Case de la Clase 2 de JAVA//

public class EjerciciosSwitchCase {
    public void ejercicioSwitchCase1() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("ingresar el numero del mes");

        int valor1 = teclado.nextInt();
        String mes = "";
        switch (valor1) {
            case 1:
                mes = "enero";
                break;
            case 2:
                mes = "febrero";
                break;
            case 3:
                mes = "marzo";
                break;
            case 4:
                mes = "abril";
                break;
            case 5:
                mes = "mayo";
                break;
            case 6:
                mes = "junio";
                break;
            case 7:
                mes = "julio";
                break;
            case 8:
                mes = "agosto";
                break;
            case 9:
                mes = "septiembre";
                break;
            case 10:
                mes = "octubre";
                break;
            case 11:
                mes = "noviembre";
                break;
            case 12:
                mes = "diciembre";
                break;
        }
        if (valor1 > 12) {
            System.out.println("error");
        } else {
            System.out.println("mes del año es: " + mes);
        }
    }

    public void ejercicio2SwitchCase() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("ingresar el numero del mes");

        int valor1 = teclado.nextInt();
        System.out.println("ingresar el numero del dia");
        int valor2 = teclado.nextInt();
        String mes = "";

        switch (valor1) {
            case 1:
            case 2:
            case 3:
                mes = "VERANO";
                if (valor1 == 3 && valor2 > 20) {
                    mes = "OTOÑO";
                }
                break;
            case 4:
            case 5:
            case 6:
                mes = "OTOÑO";
                if (valor1 == 6 && valor2 > 21) {
                    mes = "INVIERNO";
                }
                break;
            case 7:
            case 8:
            case 9:
                mes = "INVIERNO";
                if (valor1 == 9 && valor2 > 22) {
                    mes = "PRIMAVERA";
                }
                break;
            case 10:
            case 11:
            case 12:
                mes = "PRIMAVERA";
                if (valor1 == 12 && valor2 > 20) {
                    mes = "VERANO";
                }
                break;
        }
        System.out.println("ESTACION " + mes);
    }

//Ejercicios con Switch Case Adicional de la Clase 2 de JAVA//

    public void ejercicio3SwitchCase() {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese un numero menor a 4000:");

        int numero = teclado.nextInt();

        String romano = "";

        int millar = numero / 1000;
        int centena = (numero % 1000) / 100;
        int decena = (numero % 100) / 10;
        int unidad = numero % 10;

        switch (millar) {

            case 1:
                romano = romano + "M";
                break;

            case 2:
                romano = romano + "MM";
                break;

            case 3:
                romano = romano + "MMM";
                break;

        }

        switch (centena) {

            case 1:
                romano = romano + "C";
                break;
            case 2:
                romano = romano + "CC";
                break;
            case 3:
                romano = romano + "CCC";
                break;
            case 4:
                romano = romano + "CD";
                break;
            case 5:
                romano = romano + "D";
                break;
            case 6:
                romano = romano + "DC";
                break;
            case 7:
                romano = romano + "DCC";
                break;
            case 8:
                romano = romano + "DCCC";
                break;
            case 9:
                romano = romano + "CM";
                break;

        }

        switch (decena) {

            case 1:
                romano = romano + "X";
                break;
            case 2:
                romano = romano + "XX";
                break;
            case 3:
                romano = romano + "XXX";
                break;
            case 4:
                romano = romano + "XL";
                break;
            case 5:
                romano = romano + "L";
                break;
            case 6:
                romano = romano + "LX";
                break;
            case 7:
                romano = romano + "LXX";
                break;
            case 8:
                romano = romano + "LXXX";
                break;
            case 9:
                romano = romano + "XC";
                break;

        }

        switch (unidad) {

            case 1:
                romano = romano + "I";
                break;
            case 2:
                romano = romano + "II";
                break;
            case 3:
                romano = romano + "III";
                break;
            case 4:
                romano = romano + "IV";
                break;
            case 5:
                romano = romano + "V";
                break;
            case 6:
                romano = romano + "VI";
                break;
            case 7:
                romano = romano + "VII";
                break;
            case 8:
                romano = romano + "VIII";
                break;
            case 9:
                romano = romano + "IX";
                break;

        }

        if (numero > 0 && numero < 4000) {

            System.out.println("Numero Romano: " + romano);

        } else {

            System.out.println("Numero fuera de rango");

        }

    }

    public void ejercicio4SwitchCase() {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de kilos:");
        double kilos = teclado.nextDouble();

        System.out.println("Ingrese el precio por kilo:");
        double precio = teclado.nextDouble();

        double total = kilos * precio;
        double descuento = 0;
        int opcion = 0;

        if (kilos >= 0 && kilos <= 2) {
            opcion = 1;
        } else if (kilos > 2 && kilos <= 5) {
            opcion = 2;
        } else if (kilos > 5 && kilos <= 10) {
            opcion = 3;
        } else if (kilos > 10) {
            opcion = 4;
        }

        switch (opcion) {

            case 1:
                descuento = total * 0;
                break;

            case 2:
                descuento = total * 0.10;
                break;

            case 3:
                descuento = total * 0.20;
                break;

            case 4:
                descuento = total * 0.30;
                break;
        }

        System.out.println("Total de compra: " + total);
        System.out.println("Descuento: " + descuento);
        System.out.println("Total a pagar: " + (total - descuento));

    }
}