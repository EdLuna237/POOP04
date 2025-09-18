/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop4;

/**
 *
 * @author poo02alu10
 */
public class Carro {
    int anio;
    int numPuertas;
    String marca;
    String color;            
    
    public Carro(){
        
    }
    public Carro(String marca, int anio, String color, int numPuertas){
        this.marca =marca;
        this.anio=anio;
        this.color=color;
        this.numPuertas=numPuertas;
        }
    
    public void avanzar(){
        System.out.println("Coche avanza");
        }
    public void frenar(){
        System.out.println("Coche frena");
        }
    public void sonar(){
        System.out.println("Suena coche");
    }
    public void retroceder(){
        System.out.println("Coche retrocede");
    }
    public void imprimirCarro(){
        System.out.println("Marca= "+marca);
        System.out.println("Anio= "+anio);
        System.out.println("Color ="+color);
        System.out.println("Numero de puertas= "+numPuertas);
    }
    
}
