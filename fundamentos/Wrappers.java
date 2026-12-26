package fundamentos;

//import java.util.Scanner;

public class Wrappers {
	public static void main(String[] args) {
		//Wrapper uma class que envolve um tipo primitivo
		
		Byte b = 1;
		Short s = 1000;
		
		Long l = 100000L;
		
		//Scanner entrada = new Scanner(System.in);
		//Integer.parseInt(entrada.next());
		Integer i  = 100000;
		
		System.out.println(b.byteValue());
		System.out.println(s.toString());
		System.out.println(l);
		System.out.println(i);
		System.out.println(i/3);
		//entrada.close();
		
		Float f = 123.10f;
		System.out.println(f);
		
		Double d = 1234.56789;
		System.out.println(d);
		
		Boolean bo = Boolean.parseBoolean("true");
		
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase());
		
		Character c = '#';
		
		System.out.println(c.toString().toUpperCase());
		}
}
