package estruturasDeControle;

import java.util.Scanner;
import java.util.Locale;

public class If {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.US);
		System.out.println("digite sua media");
		
		double media = entrada.nextDouble();
		
		if(media >= 7) {
			System.out.println("aprovado");
			System.out.print("parabens!!!");
		}else if(media >= 4.5) {
			System.out.print("recuperação");
		}else {
			System.out.print("reprovado");
		}
		entrada.close();
	}
}
