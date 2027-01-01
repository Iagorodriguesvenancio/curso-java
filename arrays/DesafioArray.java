package arrays;

import java.util.Scanner;
import java.util.Arrays;

public class DesafioArray {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int qNotas;
		double total=0;
		
		System.out.print("quantas notas o aluno tem: ");
		qNotas = entrada.nextInt();
		
		double[] notas = new double[qNotas];
		
		for(int i = 0; i < notas.length;i++) {
			System.out.print("digite a nota " + (i+1) + " :" );
			double nota = entrada.nextDouble();
			if(nota <= 10 && nota >= 0) {
				notas[i] = nota;
			}else {
				i--;
				System.out.println("a nota tem que ser entre 0 e 10");
			}
		}	
		
		for (double nota:notas) {
			total += nota;
		}
		
		System.out.println("as notas do aluno foram: "+Arrays.toString(notas));
		System.out.println("a media do aluno foi: " + total/notas.length);
		
		entrada.close();
	}
}
