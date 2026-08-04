package com.krakedev.aliens.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
