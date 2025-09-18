/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop4;

/**
 *
 * @author Reid_
 */
public class Alumno {
    String nombre;
    int edad;
    String matricula;
    String carrera;

    public Alumno(){
    }
    public Alumno(String nombre, int edad, String matricula, String carrera){
        this.nombre = nombre;
        this.edad = edad;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public void estudiar(){
        System.out.println(nombre + " esta estudiando.");
    }
    public void hacerTarea(){
        System.out.println(nombre + " esta haciendo la tarea.");
    }
    public void presentarExamen(){
        System.out.println(nombre + " esta presentando un examen.");
    }
    public void imprimirAlumno(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
    }
}
