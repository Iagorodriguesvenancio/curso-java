package fundamentos.operadores;

public class DesafioLogicos {
	public static void main(String[] args) {
		//ambos os trabalhos comprar uma tv de 50, so um trabalho uma de 32, se for para o shoping comprar sorvete
		//trabalho na terca
		//trabalho na quinta
		
		boolean trabalho1 = true
			   ,trabalho2 = true
			   ,tv50 = trabalho1 && trabalho2
			   ,tv32 = trabalho1 ^ trabalho2
			   ,sorvete = trabalho1 || trabalho2;
		
		System.out.println("comprou tv de 50: "+tv50);
		System.out.println("comprou tv de 32: "+tv32);
		System.out.println("tomou sorvete: "+sorvete);
		
		
		
		//ambos(&&), so uma (||) 
	}
}