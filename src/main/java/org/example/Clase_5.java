package org.example;

import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.stream.Collectors;

public class Clase_5 {
    public void problema1() {
        String edad = "veinte";

        try {
            int edadNumero = Integer.parseInt(edad);
            System.out.println("La edad es: " + edadNumero);

        } catch (NumberFormatException e) {
            System.out.println("Error, la edad ingresada no es un número válido. " + e);
        }
    }

    public void problema2() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese la cantidad de productos: ");
            int cantidad = sc.nextInt();

            System.out.println("Cantidad de productos: " + cantidad);

        } catch (InputMismatchException e) {
            System.out.println("Error, debe ingresar un número entero. " + e);
        }
    }

    public void problema3() {
        List<String> paises = List.of("Argentina", "Brasil", "Alemania", "Chile", "Australia");
        List<String> paisesA = paises.stream()
                .filter(pais -> pais.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println("Paises que comienzan con A: " + paisesA);
    }

    public void problema4() {
        List<Double> precios = List.of(10.0, 25.5, 50.0, 100.0);
        precios.stream()
                .map(precio -> precio - (precio * 0.15))
                .forEach(precio -> System.out.println("Precio final: " + precio));
    }
}


