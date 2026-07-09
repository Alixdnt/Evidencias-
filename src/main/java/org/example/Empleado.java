package org.example;

public class Empleado {

        private String nombre;
        private double salario;

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public double getSalario() {
            return salario;
        }

        public void setSalario(double salario) {
            if (salario >= 1020) {
                this.salario = salario;
            } else {
                System.out.println("SALARIO INVALIDO, DEBE SER MAYOR O IGUAL A S/.1020.00");
            }
        }

    }

