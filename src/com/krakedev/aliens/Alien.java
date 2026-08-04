package com.krakedev.aliens;

public class Alien {
	// parte 2 atributos privados
	private int tamanio;
    private String color;
    private int numeroOjos;
    private int numeroBrazos;
    private int numeroPies;
    private double precioExtremidad;
    private double precioOjo;
    private double precioCuerpo;
    private double precioTotal;
        
    //parte 3: Constructor
    public Alien( int tamanio, String color) {
    	
    	//Validaciones
    	this.color=color;
    	if(tamanio <5) {
    		this.tamanio=5;
    	}else if(tamanio >30) {
    		this.tamanio=30;
    	}else
    		this.tamanio=tamanio;
    	
    	//Calculo de precios
    	this.precioCuerpo     = this.tamanio * 0.20;
        this.precioExtremidad = this.tamanio * 0.10;
        this.precioOjo        = this.tamanio * 0.05;
    }
}
