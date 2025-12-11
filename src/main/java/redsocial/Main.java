package redsocial;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("introduce el estado: ");
		String valor = sc.nextLine();
		Estado estao = Estado.valueOf(valor.toUpperCase());
		System.out.println(estado.name());
		
		Estado[] valores = Estado.values();
		for(Estado estado: valores) {
			System.out.println(estado.ordinal());
			System.out.println(estado.name());
			if estado ==Estado.COMPLETADO);
		}
	}

