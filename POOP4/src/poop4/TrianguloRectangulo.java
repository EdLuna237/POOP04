/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop4;

/**
 *
 * @author Reid_
 */
public class TrianguloRectangulo {
    double base;
    double altura;

    public TrianguloRectangulo(){
    }
    public TrianguloRectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    public double calcularHipotenusa(){
        return Math.sqrt((base*base) + (altura*altura));
    }
    public double calcularArea(){
        return (base * altura) / 2;
    }
    public double calcularPerimetro(){
        return base + altura + calcularHipotenusa();
    }
    public void imprimirTriangulo(){
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Hipotenusa: " + calcularHipotenusa());
        System.out.println("Area: " + calcularArea());
        System.out.println("Perimetro: " + calcularPerimetro());
    }
}