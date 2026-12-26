package fundamentos;

import java.util.Scanner;

public class Temperatura {
	static double converter(String op, double T ) {
		if(op.equals("C")) {
			return (T-32)*5/9;
		}
		if(op.equals("F")) {
			return (T*9/5)+32;
		}
		
		return 0.0;
		
	}
	
	public static void main(String[] args) {
		String op;
		double Tem;
		
		System.out.println("digite qual converção que fazer");
		System.out.println("C: F para C");
		System.out.println("F: C para F");
		Scanner myOBJ = new Scanner(System.in);
	
		op = myOBJ.nextLine();
		Tem = myOBJ.nextDouble();
	
		System.out.println(converter(op, Tem));
		myOBJ.close();
	}
}
