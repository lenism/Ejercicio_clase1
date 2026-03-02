package com.example;

public class personas {
    
private String nombre;
private String apellido;
private String documentoIdentidad;
private String añoNacimiento;

public personas(String nombre, String apellido, String documentoIdentidad, String añoNacimiento) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.documentoIdentidad = documentoIdentidad;
    this.añoNacimiento = añoNacimiento;
}
public void imprimirDatos() {
    System.out.println("Nombre: " + nombre);
    System.out.println("Apellido: " + apellido);
    System.out.println("Documento de Identidad: " + documentoIdentidad);
    System.out.println("Año de Nacimiento: " + añoNacimiento);  
}
public int calcularEdad(int añoActual) {
    int actual = 2026;
    int edad = actual - Integer.parseInt(añoNacimiento);
    return edad;
}   
}