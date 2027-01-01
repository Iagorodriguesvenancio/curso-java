package classe;

public class EqualsHashcode {
	public static void main(String[] args) {
		Usuario u1 = new Usuario("iago","iago@gmail.com");
		Usuario u2 = new Usuario("iago","iago@gmail.com");
		
		System.out.println(u1 == u2);
		System.out.println(u2 == u1);
		System.out.println(u1.equals(u2));
		System.out.println(u2.equals(u1));
	}
}
