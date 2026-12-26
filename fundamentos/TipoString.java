package fundamentos;

public class TipoString {
	public static void main(String[] args) {
		String s = "boa tarde"; //o valor inicia não pode ser modificado, mas pode ser substituido
		
		
		System.out.println(s.concat("!!!"));
		System.out.println(s.startsWith("boa"));
		System.out.println(s.toUpperCase().startsWith("boa"));
		System.out.println(s.endsWith("tarde"));
		System.out.println(s.length());
		System.out.println(s.equals("Boa tarde"));
		System.out.println(s.equalsIgnoreCase("Boa tarde"));
		
		var nome = "pedro";
		var sobrenome = "santos";
		var idade = 33;
		var salario = 1200.50;
		
		System.out.print("nome: "+nome+" sobrenome: "+sobrenome+"\n\n");
		
		System.out.printf("nome: %s %s tem %d e ganha R$%.2f", nome,sobrenome,idade,salario); // == String.format()
	}
}
