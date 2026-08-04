package com.krakedev.aliens.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestAlienJUnit {
	
	// parte 6 Pruebas Unitarias
	// Asignación correcta de atributos
	@Test
    public void testAtributosCorrectos() {
        Alien alien = new Alien(15, "Verde");
        assertEquals(15, alien.getTamanio());
        assertEquals("Verde", alien.getColor());
    }
	
	// Restricción tamaño mínimo
    @Test
    public void testTamanioMenorAlMinimo() {
        Alien alien = new Alien(2, "Rojo");
        assertEquals(5, alien.getTamanio());
    }

    // Restricción tamaño máximo
    @Test
    public void testTamanioMayorAlMaximo() {
        Alien alien = new Alien(50, "Azul");
        assertEquals(30, alien.getTamanio());  
    }

    // Cálculo de precios en constructor
    @Test
    public void testCalculoDePrecios() {
        Alien alien = new Alien(10, "Verde");
        assertEquals(2.0, alien.getPrecioCuerpo(), 0.0001);
        assertEquals(1.0, alien.getPrecioExtremidad(), 0.0001);
        assertEquals(0.5, alien.getPrecioOjo(), 0.0001); 
    }
    
 //Parte 7 EXTREMIDADES
 //Caso válido - agregar brazos
 @Test
 public void testAgregarBrazosValido() {
     Alien alien = new Alien(15, "Verde");
     boolean resultado = alien.agregarBrazos(4);
     assertTrue(resultado);
     assertEquals(4, alien.getNumeroBrazos());
 }

 //Caso válido - agregar piernas
 @Test
 public void testAgregarPiernasValido() {
     Alien alien = new Alien(15, "Verde");
     boolean resultado = alien.agregarPiernas(4);
     assertTrue(resultado);
     assertEquals(4, alien.getNumeroPies());
 }

 //Caso límite - exactamente 10 extremidades
 @Test
 public void testExtremidadesEnLimite() {
     Alien alien = new Alien(15, "Verde");
     boolean resultado = alien.agregarBrazos(10);
     assertTrue(resultado);
     assertEquals(10, alien.getNumeroBrazos());
 }

 //Caso límite - excede el límite de 10
 @Test
 public void testExtremidadesExcedeLimite() {
     Alien alien = new Alien(15, "Verde");
     boolean resultado = alien.agregarBrazos(11);
     assertFalse(resultado);
     assertEquals(0, alien.getNumeroBrazos()); // no se agregó nada
 }

 //Caso combinado - brazos + piernas sin exceder
 @Test
 public void testCombinado_BrazosPiernasValido() {
     Alien alien = new Alien(15, "Verde");
     alien.agregarBrazos(5);
     boolean resultado = alien.agregarPiernas(5);
     assertTrue(resultado);
     assertEquals(5, alien.getNumeroBrazos());
     assertEquals(5, alien.getNumeroPies());
 }

 //Caso combinado - brazos + piernas excede límite
 @Test
 public void testCombinado_BrazosPiernasExcede() {
     Alien alien = new Alien(15, "Verde");
     alien.agregarBrazos(6);
     boolean resultado = alien.agregarPiernas(5); // 6+5=11 > 10
     assertFalse(resultado);
     assertEquals(0, alien.getNumeroPies()); // no se agregó nada
 }
}
