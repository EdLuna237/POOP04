/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop4;

/**
 *
 * @author Reid_
 */
public class Perro {
    String nombre;
    String raza;
    int edad;
    String color;

    public Perro(){   
    }
    public Perro(String nombre, String raza, int edad, String color){
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.color = color;
    }

    public void ladrar(){
        System.out.println(nombre + " esta ladrando!");
    }
    public void correr(){
        System.out.println(nombre + " corre felizmente.");
    }
    public void dormir(){
        System.out.println(nombre + " esta durmiendo.");
    }
    public void imprimirPerro(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("Color: " + color);
    }
}