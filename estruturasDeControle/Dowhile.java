package estruturasDeControle;

import java.util.Scanner;

public class Dowhile {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		String texto = "";
		
		do {
			System.out.println("voce precisa falar as palavras magicas...");
			System.out.print("Quer sair? ");
			texto = entrada.nextLine();
		}while(!texto.equalsIgnoreCase("por favor"));
		
		System.out.print("\n obrigado!!!");
		
		entrada.close();
	}
}
