/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author LENOVO
 */

// La clase HondaCivic hereda de la clase AutoMovil
// Esto significa que HondaCivic puede usar los atributos y métodos de AutoMovil
public class HondaCivic extends AutoMovil {
    
    // ---------------- Constructor ----------------
    
    // Llama al constructor de la clase padre (AutoMovil) usando 'super'
    // La marca "Honda" ya se asigna directamente aquí
public HondaCivic(String modelo, int anioFabricacion, double velocidad) {
  super("Honda", modelo, anioFabricacion, velocidad);
  System.out.println("Constructor de HondaCivic");  
  System.out.println("");
}


    // ---------------- Sobrescritura de métodos ----------------

    // Se usa @Override para indicar que estamos cambiando el comportamiento
    // del método original que estaba en AutoMovil.

@Override
public void encender() {
    // Aquí el mensaje cambia para hacerlo específico del Honda Civic
    System.out.println("El Automovil " + getMarca() + " " + getModelo() + " esta encendido");
}

@Override
public void acelerar() {
    // Aumenta la velocidad en 20 km/h en lugar de 10, como en la clase padre

  setVelocidad(getVelocidad() + 20);
  System.out.println("El Honda EX ha acelerado rapidamente, BRUM BRUM!! Velocidad actual: " + getVelocidad() + " km/h");
}   
  }
