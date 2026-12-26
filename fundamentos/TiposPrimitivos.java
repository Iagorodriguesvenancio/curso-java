package fundamentos;

public class TiposPrimitivos {
	public static void main(String[] args) {
		//informações do funcionario
		
		//tipos numéricos inteiros
		byte anosDeEmpresa = 23;
		short numeroDeVoos = 542;
		int id = 56789;
		long pontosAcumulador = 3_134_845_223L; //precisa de um l ou L no final se o valor for acima de um int
		
		//tipos numéricos real
		
		float salario = 11_445.44F;
		double vendaAcumuladas = 2__991_797_103.01;
		
		//tipo booleano
		
		boolean estaDeFerias = false;
		
		//tipo caractere
		
		char status = 'A';
		
		//dias de empresa
		System.out.println(anosDeEmpresa*365);
		
		//numero de viagem
		System.out.println(numeroDeVoos/2);
		
		
		//pontos real
		System.out.println(pontosAcumulador/vendaAcumuladas);
		
		System.out.println(id + ": ganha" + salario);
		System.out.println(estaDeFerias);
		
		System.out.println("status:" + status);
		
	}
}
