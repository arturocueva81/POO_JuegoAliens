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
	 
	//PARTE 8: OJOS
	//Caso válido
	@Test
	public void testAgregarOjosValido() {
	  Alien alien = new Alien(10, "Verde");
	  boolean resultado = alien.agregarOjos(2);
	  assertTrue(resultado);
	  assertEquals(2, alien.getNumeroOjos());
	}
	
	//Caso límite - exactamente el máximo
	@Test
	public void testAgregarOjosEnLimite() {
	  Alien alien = new Alien(10, "Verde");
	  boolean resultado = alien.agregarOjos(3);
	  assertTrue(resultado);
	  assertEquals(3, alien.getNumeroOjos());
	}
	
	//Caso inválido - excede el máximo
	@Test
	public void testAgregarOjosExcedeLimite() {
	  Alien alien = new Alien(10, "Verde");
	  boolean resultado = alien.agregarOjos(4);
	  assertFalse(resultado);
	  assertEquals(0, alien.getNumeroOjos());
	}
	
	//Caso tamaño mediano (11-20) máx 5 ojos
	@Test
	public void testAgregarOjosTamanioMediano() {
	  Alien alien = new Alien(15, "Azul");
	  boolean resultado = alien.agregarOjos(5);
	  assertTrue(resultado);
	  assertEquals(5, alien.getNumeroOjos());
	}
	
	//Caso tamaño grande (21-30) máx 7 ojos
	@Test
	public void testAgregarOjosTamanioGrande() {
	  Alien alien = new Alien(25, "Rojo");
	  boolean resultado = alien.agregarOjos(7);
	  assertTrue(resultado);
	  assertEquals(7, alien.getNumeroOjos());
	}
	
	//PARTE 10: PRUEBAS FINALES
	// Cálculo correcto del precio total con brazos
	@Test
	public void testPrecioTotalConBrazos() {
	    Alien alien = new Alien(10, "Verde"); // cuerpo=2.0, extremidad=1.0, ojo=0.5
	    alien.agregarBrazos(4);
	    assertEquals(6.0, alien.getPrecioTotal(), 0.0001);
	}

	// Cálculo correcto del precio total con piernas
	@Test
	public void testPrecioTotalConPiernas() {
	    Alien alien = new Alien(10, "Verde");
	    alien.agregarPiernas(3);
	    assertEquals(5.0, alien.getPrecioTotal(), 0.0001);
	}

	// Cálculo correcto del precio total con ojos
	@Test
	public void testPrecioTotalConOjos() {
	    Alien alien = new Alien(10, "Verde");
	    alien.agregarOjos(2);
	    assertEquals(3.0, alien.getPrecioTotal(), 0.0001);
	}

	// Cálculo correcto del precio total completo
	@Test
	public void testPrecioTotalCompleto() {
	    Alien alien = new Alien(15, "Verde"); 
	    alien.agregarBrazos(4);
	    alien.agregarPiernas(3);
	    alien.agregarOjos(5);
	    assertEquals(17.25, alien.getPrecioTotal(), 0.0001);
	}

	// Restricción de negocio - precio total no cambia si falla agregar brazos
	@Test
	public void testPrecioTotalNocambiaSiFalla() {
	    Alien alien = new Alien(10, "Verde");
	    alien.agregarBrazos(5);
	    double precioAntes = alien.getPrecioTotal();
	    alien.agregarBrazos(6); 
	    assertEquals(precioAntes, alien.getPrecioTotal(), 0.0001);
	}

	// Restricción de negocio - precio total no cambia si falla agregar ojos
	@Test
	public void testPrecioTotalNocambiaSiFallaOjos() {
	    Alien alien = new Alien(10, "Verde"); 
	    alien.agregarOjos(2);
	    double precioAntes = alien.getPrecioTotal();
	    alien.agregarOjos(2);
	    assertEquals(precioAntes, alien.getPrecioTotal(), 0.0001); 
	}
}
