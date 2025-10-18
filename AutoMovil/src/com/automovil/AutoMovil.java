/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author LENOVO
 */

public class AutoMovil {
    
    // Atributos privados (encapsulación)
    // Solo se pueden acceder con getters y setters
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private double velocidad;
    
    // Constructor de la clase AutoMovil
    // Se ejecuta al crear un nuevo objeto y muestra un mensaje en pantalla
    public AutoMovil (String marca, String modelo, int anioFabricacion, double velocidad) {
    System.out.println("\n----------------------------------------------");
    System.out.println("Constructor de AutoMovil:");
    System.out.println("");
    
    // Se asignan los valores que llegan por parámetro a los atributos
    this.marca = marca;
    this.modelo = modelo;
    this.anioFabricacion = anioFabricacion;
    this.velocidad = velocidad;
       
}
    
    // ---------------- Getters y Setters ----------------
    
    // Métodos para acceder y modificar los atributos privados
    public String getMarca() {
    return marca;
 }
    
    public void setMarca(String marca) {
    this.marca = marca;
}
    
    public String getModelo() {
    return modelo;
}
    
    public void setModelo(String modelo) {
    this.modelo = modelo;
}
    
    public int getAnioFabricacion(){
    return anioFabricacion;
}
    
    public void setAnioFabricacion(int anioFabricacion) {
    this.anioFabricacion = anioFabricacion;
}
    
    public double getVelocidad(){
    return velocidad;
}
    
    public void setVelocidad(double velocidad){
    this.velocidad = velocidad;
}
    
    // ---------------- Métodos de la clase ----------------

    
    // Método para encender el automóvil    
    public void encender() {
      System.out.println("El AutoMovil " + marca + " " + modelo + " esta encendido.");
}
    
    // Método para acelerar el automóvil
    public void acelerar() {
      velocidad += 10; // Aumenta 10 km/h cada vez que se llama.
      System.out.println("El AutoMovil ha acelerado. Velocidad actual: " + velocidad + " km/h");
}
    
    // Método que muestra toda la información del automóvil
    public void mostrarInformacion() {
      System.out.println("Automovil: " + marca + " " + modelo + ", Año: " + anioFabricacion + ", Velocidad: " + velocidad);
}
    
     // Método que calcula la antigüedad del vehículo
    public int calAntiguedad() {
    return 2025 - anioFabricacion; // Año actual - año de fabricación
}
    }
