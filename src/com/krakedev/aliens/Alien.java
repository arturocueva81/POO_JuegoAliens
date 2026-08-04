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
    	this.precioCuerpo = this.tamanio * 0.20;
        this.precioExtremidad = this.tamanio * 0.10;
        this.precioOjo = this.tamanio * 0.05;
    }

	//Parte 4 Metodos basicos
    //Crear getters sin setters
    public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}
	
	//metodo imprimir
	public void imprimir() {
		System.out.println("------ ALIEN ------");
		System.out.println(
				"Tamaño: "+tamanio+
				"; Color: "+ color+
				"; Ojos: "+numeroOjos+
				"; Brazos: "+numeroBrazos+
				"; Pies: "+numeroPies+
				"; Precio Cuerpo: "+precioCuerpo+
				"; Precio Extremidad: "+precioExtremidad+
				"; Precio Ojo: "+precioOjo+
				"; PRECIO TOTAL: "+precioTotal
				);
	}
	
	//Parte 7 Extremidades
	//agregarBrazos
	public boolean agregarBrazos(int cantidad) {
	    if (numeroBrazos + numeroPies + cantidad > 10) {
	        return false;
	    }
	    numeroBrazos += cantidad;
	    calcularPrecioTotal();
	    return true;
	}

	//agregarPiernas
	public boolean agregarPiernas(int cantidad) {
	    if (numeroBrazos + numeroPies + cantidad > 10) {
	        return false;
	    }
	    numeroPies += cantidad;
	    calcularPrecioTotal();
	    return true;
	}
	
	//Parte 8 OJOS
	// agregarOjos
	public boolean agregarOjos(int cantidad) {
	    int maxOjos;
	    if (tamanio <= 10) {
	        maxOjos = 3;
	    } else if (tamanio <= 20) {
	        maxOjos = 5;
	    } else {
	        maxOjos = 7;
	    }

	    if (numeroOjos + cantidad > maxOjos) {
	        return false;
	    }
	    numeroOjos += cantidad;
	    calcularPrecioTotal();
	    return true;
	}
	
	//Parte 9
	//calcularPrecioTotal
		private void calcularPrecioTotal() {
		    int totalExtremidades = numeroBrazos + numeroPies;
		    precioTotal = precioCuerpo + (totalExtremidades * precioExtremidad) + (numeroOjos * precioOjo);
		}
    
}
