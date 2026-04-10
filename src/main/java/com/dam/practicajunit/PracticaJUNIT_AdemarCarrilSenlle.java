/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.dam.practicajunit;

/**
 *
 * @author ademar.carrilsenlle
 */
public class PracticaJUNIT_AdemarCarrilSenlle {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int radio=5;
        Circulo circulo1 = new Circulo(radio);
        if (circulo1.getRadio()!=radio) {
            System.out.println("no igual");
        } else {
            System.out.println("igual");
        }
    }
    
}
