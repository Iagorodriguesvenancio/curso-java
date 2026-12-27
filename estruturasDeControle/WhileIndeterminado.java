package estruturasDeControle;

import java.util.Scanner;

public class WhileIndeterminado {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		String palavra = "";
		
		while(!palavra.equalsIgnoreCase("sair")) {
			System.out.println("digite algo ou digite sair para terminar o programa");
			palavra = entrada.nextLine();
			System.out.println(palavra);
		}
		entrada.close();
	}
}
