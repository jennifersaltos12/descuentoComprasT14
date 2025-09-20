package com.mycompany.mavenproject3;

public class Mavenproject3 {

    public static void main(String[] args) {
        
        System.out.println(calcular_Descuento(410,75));
        System.out.println(calcular_Descuento(200,25));
        System.out.println(calcular_Descuento(125,10));
    }
    
    static public double calcular_Descuento(double valorCompra, double porcentajeDescuento){
       //double valorDescuento;
       
       double valorDescuento=(valorCompra*porcentajeDescuento)/100;
       return valorDescuento;
    } 
}