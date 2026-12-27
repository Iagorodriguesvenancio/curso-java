package estruturasDeControle;

import java.util.Scanner;

public class IfElseIf {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("digite a nota: ");
		double nota = entrada.nextDouble();
		
		if(nota > 10 || nota < 0) {
			System.out.print("nota invalida");
		}else if(nota >= 8.1) {
			System.out.print("conceito A");
		}else if(nota >= 6.1) {
			System.out.print("conceito B");
		}else if(nota >= 4.1) {
			System.out.print("conceito c");
		}else {
			System.out.print("conceito F");
		}
		
		
		entrada.close();
	}
}
