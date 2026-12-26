package fundamentos;

import java.util.Scanner;

public class TipoStringEquals {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		String s = new String("a");
		System.out.println("sim" == "sim");
		System.out.println("a".equals(s)+"\n");
		
		String s2 = entrada.nextLine();
		
		System.out.println(s2 == "2");
		System.out.println(s2.trim().equals("2"));
		entrada.close();
	}
}
