package com.example;

public class Main {
    public static void main(String[] args) {
        personas persona1 = new personas("Juan", "Pérez", "12345678", "1990");
        personas persona2 = new personas("María", "Gómez", "87654321", "1985");

        System.out.println("Datos de la persona 1:");
        persona1.imprimirDatos();
        System.out.println("Edad de la persona 1: " + persona1.calcularEdad(2026) + " años");

        System.out.println("\nDatos de la persona 2:");
        persona2.imprimirDatos();
        System.out.println("Edad de la persona 2: " + persona2.calcularEdad(2026) + " años");
    }
}