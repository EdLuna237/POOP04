/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop4;

/**
 *
 * @author poo02alu10
 */
public class Profesor {
    String materiaQueImparte;
    double horarioDeClase;
    String division;
    String universidad;
    
    public Profesor(){
    
      
    }
    public Profesor(String materiaQueImparte,double horarioDeClase,String division,String universidad){
        this.materiaQueImparte= materiaQueImparte;
        this.horarioDeClase= horarioDeClase;
        this.division=division;
        this.universidad=universidad;
    }
    
public void pasarLista(){
    System.out.println("Pasando lista...");
}
public void calificarTareas(){
    System.out.println("Calificando tareas...");
}
public void hacerExamen(){
    System.out.println("Haciendo examen...");
}
public void imprimirProfesor(){
    System.out.println("Materia que imparte: "+materiaQueImparte);
    System.out.println("Horario de clase: "+horarioDeClase);
    System.out.println("Division a la que pertenece: "+division);
    System.out.println("Universidad donde trabaja: "+universidad);
}
}
    


