package com.krakedev.aliens.test;

import com.krakedev.aliens.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		//Parte 5 Prueba de constructores
		Alien alien1 = new Alien(15, "Verde");
        alien1.imprimir();

        Alien alien2 = new Alien(2, "Rojo");
        alien2.imprimir();

        Alien alien3 = new Alien(50, "Azul");
        alien3.imprimir();

	}

}
