package estruturasDeControle.exercicios;
import java.util.Scanner;

public class Exercicio1 {
	public static void main(String[] args) {
		int n;
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("digite um numero entre 1 e 10");
		n = entrada.nextInt();
		if(n < 10 && n >=0) {
			if(n%2==0){
				System.out.printf("o valor %d é par",n);
			}else {
				System.out.printf("o valor %d é impar",n);
			}	
		}else {
			System.out.println("valor invalido");
		}
		
		entrada.close();
		
	}
}
