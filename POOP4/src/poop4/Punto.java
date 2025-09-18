package poop4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author poo02alu10
 */
public class Punto {
    //Atributos
    int x;
    int y;
    
    //Metodos
    //Metodo constructos
    public Punto(){
        //semejante a x=0; y =0; pero no es necesario en Java
    }
    public Punto(int x,int y){
        this.x= x;
        this.y= y;
    }
    
    //Metodo de acción
    public void imprimirPunto(){
        System.out.println("("+x+","+y+")");
    }
            
    
}
