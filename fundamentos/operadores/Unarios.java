package fundamentos.operadores;

public class Unarios {
	public static void main(String[] args) {
		int a = 1;
		int b = 2;
		
		//posfixada
		a++; // a = a + 1;
		a--; // a = a -1;
		
		//prefixada
		++b; // b = b + 1; 
		--b; // a = b - 1;
		
		System.out.println(++a == b--);
		System.out.println(a + " " + b);
		
	}
}
