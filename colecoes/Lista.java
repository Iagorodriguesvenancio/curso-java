package colecoes;

import java.util.ArrayList;
import java.util.List;

public class Lista {
	public static void main(String[] args) {
		List <Usuario> lista = new ArrayList<Usuario>();
		
		Usuario u1 = new Usuario("Lia"); 
		
		lista.add(new Usuario("Carlos"));
		lista.add(new Usuario("Carlos"));
		lista.add(new Usuario("Bia"));
		lista.add(new Usuario("Iago"));
		lista.add(u1);
		lista.add(u1);
	
		System.out.println(lista.get(2)); // acessar pelo indice
		
		System.out.println(">>>> "+lista.remove(0));
		System.out.println(lista.remove(new Usuario("Bia")));
		System.out.println("tem ? "+lista.contains(new Usuario("Iago")));
		System.out.println("tem ? "+lista.contains(u1));
		
		for(Usuario u: lista) {
			System.out.println(u.nome);
		}
	}
}
