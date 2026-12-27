package estruturasDeControle;

import java.util.Scanner;

public class DiaSemana {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("digite o dia da semana: ");
		String diaSemana = entrada.next().toLowerCase();
		
		if(diaSemana.equals("domingo")){
			System.out.print(diaSemana + " é o 1 dia da semana");
		}else if(diaSemana.equals("segunda")){
			System.out.print(diaSemana + " é o 2 dia da semana");
		}else if(diaSemana.equals("terça") || diaSemana.equals("ter") ){
			System.out.print(diaSemana + " é o 3 dia da semana");
		}
		else if(diaSemana.equals("quarta")){
			System.out.print(diaSemana + " é o 4 dia da semana");
		}
		else if(diaSemana.equals("quinta")){
			System.out.print(diaSemana + " é o 5 dia da semana");
		}
		else if(diaSemana.equals("sexta")){
			System.out.print(diaSemana + " é o 6 dia da semana");
		}else if(diaSemana.equals("sábado") || diaSemana.equals("sabado")  ){
			System.out.print(diaSemana + " é o 7 dia da semana");
		}else {
			System.out.print("dia da semana invalido");
		}
		
		entrada.close();
	}
}
