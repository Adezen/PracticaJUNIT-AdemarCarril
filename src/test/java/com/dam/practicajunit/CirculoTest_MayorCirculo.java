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
 * @author Ademar.carrilsenlle
 */
public class CirculoTest_MayorCirculo {
    
    public CirculoTest_MayorCirculo() {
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
    public void testMayorCirculo() {
        System.out.println("mayorCirculo");
        Circulo circulo1 = new Circulo(5.0);
        Circulo circulo2 = new Circulo(4.0);
        assertEquals(circulo1, Circulo.mayorCirculo(circulo1,circulo2));
    }
    
}
