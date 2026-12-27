package estruturasDeControle.exercicios;

import java.util.Scanner;

public class Exercicio4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int maiorFinal = 0, digitado;
		for(int i = 0;i<10;i++) {
			System.out.print("digite um numero: ");
			digitado = entrada.nextInt();
			if(maiorFinal < digitado) {
				maiorFinal = digitado;	
			}
		}
		System.out.printf("o maior numero digitado foi %d",maiorFinal);
		entrada.close();
	}
}
