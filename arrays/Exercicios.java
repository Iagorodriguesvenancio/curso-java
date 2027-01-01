package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Exercicios {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		double[] notasAlunoA = new double[3];
		double media = 0;
		
		for(int i = 0; i < notasAlunoA.length;i++) {
			System.out.print("digite a nota do aluno: ");
			double nota =  entrada.nextDouble();
			if(nota <= 10 ) {
				notasAlunoA[i] = nota;				
				media += notasAlunoA[i];
			}else {
				System.out.println("nota invalida, a nota tem que ser entre 0 e 10");
				i--;
			}
		}
		
		System.out.println("notas do aluno: "+Arrays.toString(notasAlunoA));
		System.out.println("media do aluno: "+media/notasAlunoA.length);
		entrada.close();
	}
}
