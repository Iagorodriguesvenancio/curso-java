package estruturasDeControle.exercicios;

import java.util.Random;
import java.util.Scanner;

public class Exercicio3 {
	public static void main(String[] args) {
		Random random = new Random();
		Scanner entrada = new Scanner(System.in);
		
		int numeroAleatorio = random.nextInt(100)+1,numeroDigitado=0,contador=10;
		
		do{
			System.out.print(contador + " ❤️: digite um numero: ");
			numeroDigitado = entrada.nextInt();
			
			if(numeroAleatorio == numeroDigitado) {
				System.out.println("você ganhou!!!");
				break;
			}
			
			if(numeroAleatorio > numeroDigitado) {
				System.out.println("Maior");
			}
			if(numeroAleatorio < numeroDigitado) {
				System.out.println("Menor");
			}
			contador--;
		}while(contador > 0);
		
		if(contador == 0) {
			System.out.println("você perdeu, o numero era " + numeroAleatorio);
		}
		
		entrada.close();
	}
}
