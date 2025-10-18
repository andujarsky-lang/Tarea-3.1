/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author LENOVO
 */

public class Main {
    
   public static void main(String[] args) {
       
       // Crear un objeto de la clase AutoMovil
        AutoMovil auto1 = new AutoMovil("Toyota", "Corolla", 2019, 100);
       // Llamamos a los métodos del objeto auto1
        auto1.mostrarInformacion();
        auto1.encender();
        auto1.acelerar();
        System.out.println("Antiguedad del auto: " + auto1.calAntiguedad() + " años\n");
        
        // Crear un objeto de la clase HondaCivic (subclase de AutoMovil)
        HondaCivic civic1 = new HondaCivic("EX", 2022, 120);
        // Llamamos a los métodos del objeto civic1
        civic1.mostrarInformacion();
        civic1.encender();
        civic1.acelerar();
        System.out.println("Antiguedad del auto: " + civic1.calAntiguedad() + " años");
        
    }
}
