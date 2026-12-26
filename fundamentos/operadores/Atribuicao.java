package fundamentos.operadores;

public class Atribuicao {
	public static void main(String[] args) {
		int a = 3;
		int b = 4;
		int c = a+b;
		System.out.print(c);
		c += b; // c = c + b; 
		c -= a; // c = c - a; 
		c *= b; // c = c * b; 
		c /= a; // c = c / a; 
		c %= 2; // c = c % 2;
		
		c++;
		
		
	}
}
