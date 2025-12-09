package com.dairarobledo.tarea;

public class MainTereaSimple {
	
	public static void main(String [] args) {
		TareaSimple objeto1 = new TareaSimple();
		objeto1.titulo = "Nueva Tarea";
		System.out.println(objeto1.titulo);
		
		TareaSimple objeto2 = new TareaSimple("otra tarea", false);
		System.out.println(objeto2.titulo);
		
	}
	 
}
