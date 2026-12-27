package estruturasDeControle;
import java.util.Scanner;

public class DesafioWhile {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int contador = 0;
		double total = 0,media,nota=0;
		
		while(nota != -1) {
			System.out.print("digite a nota(ou -1 para sair): ");
			nota = entrada.nextDouble();
			if(nota <= 10 && nota > -1) {		
				total += nota;
				contador++;
			}
		}
		
		media = total/contador;
		System.out.print("a media da turma na prova foi de: "+media);
		entrada.close();
	}
	
}
