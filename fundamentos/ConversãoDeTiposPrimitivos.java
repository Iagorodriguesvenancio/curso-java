package fundamentos;

public class ConversãoDeTiposPrimitivos {
	public static void main(String[] args) {
		
		double a = 1; // implícita
		System.out.println(a);
		
		float b = (float) 1.234567890;//explícita (CAST)
		
		System.out.println(b);
		
		int c = 128;
		byte d = (byte) c;
		
		System.out.println(d);
		
		
	}
}
