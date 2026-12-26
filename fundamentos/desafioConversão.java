package fundamentos;

import java.util.Scanner;

public class desafioConversão {
	public static void main(String[] args) {
		String valor1,valor2,valor3;
		double salario1,salario2,salario3;
		
		Scanner entrada = new Scanner(System.in);
		System.out.println("digite seu salario dos ultimos 3 meses");
		valor1 = entrada.next().replace(",", ".");
		valor2 = entrada.next().replace(",", ".");
		valor3 = entrada.next().replace(",", ".");
		
		salario1 = Double.parseDouble(valor1);
		salario2 = Double.parseDouble(valor2);
		salario3 = Double.parseDouble(valor3);
		
		System.out.print("media salarial: "+(salario1+salario2+salario3)/3);
		entrada.close();
	}

}
