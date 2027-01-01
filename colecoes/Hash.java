package colecoes;

import java.util.HashSet;

public class Hash {
	public static void main(String[] args) {
		HashSet<Usuario> usuarios = new HashSet<Usuario>();
		
		usuarios.add(new Usuario("iago"));
		usuarios.add(new Usuario("pedro"));
		usuarios.add(new Usuario("carlos"));
		usuarios.add(new Usuario("maria"));
		
		System.out.print(usuarios.contains(new Usuario("maria")));
	
	}
}
