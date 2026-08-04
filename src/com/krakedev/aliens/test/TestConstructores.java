package com.krakedev.aliens.test;

import com.krakedev.aliens.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		//Parte 5 Prueba de constructores
		Alien alien1 = new Alien(10, "Verde");
		System.out.println(" ALIEN 1 INICIAL: ");
        alien1.imprimir();

        Alien alien2 = new Alien(2, "Rojo");
        System.out.println(" ALIEN 2 INICIAL: ");
        alien2.imprimir();

        Alien alien3 = new Alien(50, "Azul");
        System.out.println(" ALIEN 3 INICIAL: ");
        alien3.imprimir();
        
        //Parte 9 Precio Total
        Alien alien4 = new Alien(15, "Verde");
        System.out.println(" ALIEN 4 INICIAL: ");
        alien4.imprimir();

        alien4.agregarBrazos(4);
        alien4.agregarPiernas(3);
        alien4.agregarOjos(5);
        System.out.println(" ALIEN 4 COMPLETO: ");
        alien4.imprimir();

        // Alien tamaño menor al mínimo (ajusta a 5)
        Alien alien5 = new Alien(2, "Rojo");
        System.out.println(" ALIEN 5 INICIAL: ");
        alien5.imprimir();

        alien5.agregarBrazos(2);
        alien5.agregarPiernas(2);
        alien5.agregarOjos(3); 
        System.out.println(" ALIEN 5 COMPLETO: ");
        alien5.imprimir();

        // Alien tamaño mayor al máximo (ajusta a 30)
        Alien alien6 = new Alien(50, "Azul");
        System.out.println(" ALIEN 6 INICIAL: ");
        alien6.imprimir();

        alien6.agregarBrazos(5);
        alien6.agregarPiernas(5);
        alien6.agregarOjos(7); 
        System.out.println(" ALIEN 6 COMPLETO: ");
        alien6.imprimir();

	}

}
