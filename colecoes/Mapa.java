package colecoes;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Mapa {
	public static void main(String[] args) {
		Map<Integer,String> usuarios = new HashMap<>();
				
		usuarios.put(1, "roberto"); //adiciona e substitui se ja tiver um valor na chave
		usuarios.put(20, "carlos");
		usuarios.put(8, "Rebeca");
		usuarios.put(2, "jaison");
		
		System.out.println(usuarios.size());
		System.out.println(usuarios.isEmpty());
		System.out.println(usuarios.keySet());
		System.out.println(usuarios.values());
		System.out.println(usuarios.entrySet());
		System.out.println(usuarios.containsKey(20));
		System.out.println(usuarios.containsValue("rebeca"));
		System.out.println(usuarios.get(20));
		
		System.out.println(usuarios.remove(2));
		System.out.println(usuarios.remove(1,"fabio"));
		
		for(int chave:usuarios.keySet()) {
			System.out.println(chave);
		}
		
		for(String usurio:usuarios.values()) {
			System.out.println(usurio);
		}
		
		for(Entry<Integer,String> registro: usuarios.entrySet()) {
			System.out.println(registro.getKey() + " ===> " + registro.getValue());
		}
	}
}
