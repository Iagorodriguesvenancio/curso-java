package fundamentos;

import java.util.Scanner;

public class Console {
	public static void main(String[] args) {
		System.out.print("bom ");
		System.out.print("dia\n\n");
		System.out.println("bom dia");
		
		System.out.printf("Megasena: %d%d%d%d%d%d",1,2,3,4,5,6);
		System.out.printf("salario: %.1f%n%n",12345.566789);
		
	
		Scanner entrada = new Scanner(System.in);
		System.out.print("digite seu nome: ");
		System.out.printf("nome: %s%n", entrada.nextLine());
		System.out.print("digite seu sobrenome: ");
		System.out.printf("sobrenome: %s%n", entrada.nextLine());
		System.out.print("digite sua idade: ");
		System.out.printf("idade: %d%n", entrada.nextInt());
		
		entrada.close();
		
	}
}
