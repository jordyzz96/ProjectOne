/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author alum01
 */
public class JavaApplication1 {

    public static void main(String[] args) { 
        final float radi = 12.0f;
        float radi_c = radi * radi;
        float perimetre;
        float area;
        float pi = 3.14f;
        
        System.out.println("P E R I M E T R E");        
        perimetre = pi * 2 * radi;
        System.out.println(perimetre);
        System.out.println("");
        
        
        System.out.println("A R E A");
        area = pi * radi_c;
        System.out.println(area);

    }
    
    
    
    // Tots els errors que es presenten a l'exercici són errors de sintaxi,
    //ja que a causa d'una lletra mal escrita o un punt i coma que falta,
    //tot el codi es corromp i no s'executa correctament.
}
