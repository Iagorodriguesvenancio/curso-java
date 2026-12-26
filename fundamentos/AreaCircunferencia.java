package fundamentos;

import java.util.Scanner;

public class AreaCircunferencia {
	public static void main(String[] args) {
		//double -> tipo da variavel numerica com casas decimais
		double raio, area;
		// final -> transforma uma variavel em uma constante
		final double pi = 3.14159;	
		
		System.out.println("digite seu raio: ");
		// usa a biblioteca Scanner para ler o que o usuario ira escrever no terminal e depois a passa para uma variavel
		Scanner myObj = new Scanner(System.in);
		
		raio = myObj.nextDouble();
		area = pi*raio*raio;
		myObj.close();
		System.out.println("área: "+area);
	}
}
