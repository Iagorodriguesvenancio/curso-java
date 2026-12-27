package estruturasDeControle.exercicios;
import java.time.Year;

public class Exercicio2 {
	public static void main(String[] args) {
		int ano = Year.now().getValue(); 
		
		if(ano%400==0 || ano%4==0 && ano%100 !=0) {
			System.out.print(ano + " é um ano bissexto");
		}else {
			System.out.print(ano + " não é um ano bissexto");
		}
		

	}
}
