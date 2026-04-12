
package org.miguelguzman.controller;

/**
 *
 * @author informatica
 */
public class ControllerMatematica {
   
    public static double  calcularSalario(int horas, double costo, double totalSalrio) {
        return horas * costo;
        
     }
    public double calcularAreaTriangulo(int base, int altura){
        double area;
        area = (base * altura)/2;
        return area;
    }
    public double promedio(int nota1, int nota2, int nota3){
        return (nota1+nota2+nota3)/3;
    }
    
    public double convertirTemperatura(double celcius){
        double farenheigt;
        
        farenheigt = celcius* (9/5)+32;
        return farenheigt;
    }
    
    public double calcularPerimetroCircular(double radio){
        return 2 * Math.PI * radio;
    }
    
    public double calcularVolumenCilindro(double radio, double altura){
        return Math.PI * Math.pow(radio,2)* altura;
    }
    public double calcularHipotenusa(double catetoA, double catetoB){
        return Math.sqrt(Math.pow(catetoA,2)+ Math.pow(catetoB,2));
    }
    public int convertirDiasAMinutos(int dias){
        return dias * 24 * 60;
    }
    public int calcularResto(int dividendo, int divisor){
        return dividendo % divisor;
    }
    
    public int elevarAlcubo(int numero){
        return (int) Math.pow(numero,3);
    }
    }
    

