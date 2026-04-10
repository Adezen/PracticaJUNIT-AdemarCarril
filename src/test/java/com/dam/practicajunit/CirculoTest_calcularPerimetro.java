/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author adema
 */
public class CirculoTest_calcularPerimetro {
    
    public CirculoTest_calcularPerimetro() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testCalcularPerimetro() {
        System.out.println("calcularPerimetro");
        Circulo instance = new Circulo(5);
        double expResult = 35.0;
        double result = instance.calcularPerimetro();
        assertEquals(expResult, result, 0);
    }

    //resultado Radio 5 = 31.41592653589793
    
}
