package fundamentos.operadores;

public class Ternario {
	public static void main(String[] args) {
		double media = 7.3;
		
		String resultadoParcial = media >= 5 ? "em recuperação":"reprovado";
		String resultado = media >= 7.0 ? "aprovado":resultadoParcial;
		
		System.out.println("o aluno esta " + resultado);
	}
}
