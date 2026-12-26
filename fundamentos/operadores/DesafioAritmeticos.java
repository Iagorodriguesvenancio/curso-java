package fundamentos.operadores;

public class DesafioAritmeticos {
	public static void main(String[] args) {
		double
		a = Math.pow(6*(3+2),2),
		b = Math.pow( ((1-5)*(2-7))/2, 2),
		c = Math.pow( (a/6-b), 3),
		d = Math.pow(10, 3)
		;
		
		System.out.print(c/d);
	}
}
