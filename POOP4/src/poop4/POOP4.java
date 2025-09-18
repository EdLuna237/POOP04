/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poop4;

/**
 *
 * @author poo02alu10
 */
public class POOP4 {
    public static void main(String[] args) {
        // Punto
        Punto punto1 = new Punto();
        punto1.imprimirPunto();
        punto1.x = 4;
        punto1.y = 7;
        punto1.imprimirPunto();

        Punto punto2 = new Punto(10, 88);
        punto2.imprimirPunto();
        System.out.println("Punto2 x= " + punto2.x);

        // Carro
        Carro carro1 = new Carro();
        carro1.anio = 2020;
        carro1.numPuertas = 4;
        carro1.marca = "Honda";
        carro1.color = "Rojo";
        carro1.imprimirCarro();

        Carro carro2 = new Carro("Suzuki", 2022, "Gris", 4);
        carro2.imprimirCarro();
        carro2.avanzar();
        carro2.sonar();

        // Profesor
        Profesor profesor1 = new Profesor("POO", 10.30, "Ingenieria", "UNAM");
        profesor1.imprimirProfesor();
        profesor1.pasarLista();
        profesor1.calificarTareas();

        // Perro
        Perro perro1 = new Perro("Firulais", "Labrador", 3, "Marron");
        perro1.imprimirPerro();
        perro1.ladrar();
        perro1.correr();

        // Triángulo Rectángulo
        TrianguloRectangulo t1 = new TrianguloRectangulo(3, 4);
        t1.imprimirTriangulo();

        // Alumno
        Alumno alumno1 = new Alumno("Ana Perez", 20, "A12345", "Computacion");
        alumno1.imprimirAlumno();
        alumno1.estudiar();
        alumno1.presentarExamen();
    }
}