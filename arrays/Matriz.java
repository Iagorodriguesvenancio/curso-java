package arrays;

import java.util.Scanner;
import java.util.Arrays;

public class Matriz {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int qAlunos, qNotas;
		
		System.out.print("digite a quantidade de alunos: ");
		qAlunos = entrada.nextInt();

		System.out.print("digite a quantidade de notas: ");
		qNotas = entrada.nextInt();
		
		double[][] notasDaTurma = new double[qAlunos][qNotas];
		double total = 0,media;
		
		for(int i = 0; i<notasDaTurma.length;i++) {
			for(int j = 0;j<notasDaTurma[0].length;j++){
				System.out.print("digite a " + (j+1) + " do aluno " + (i+1) +":");
				double nota = entrada.nextDouble();
				
				if(nota >= 0 && nota <= 10) {
					notasDaTurma[i][j] = nota;
					total += nota; 
				}else {
					i--;
					System.out.print("a nota tem que esta entre 0 e 10");
				}
			}
		}
		
		media = total/(qAlunos*qNotas);
		
		for(double[] notasDoAluno:notasDaTurma) {
			System.out.println("as notas do aluno foram "+Arrays.toString(notasDoAluno));
		}
		
		System.out.print("a media da turma foi "+ media);
	
		entrada.close();
	}
}
