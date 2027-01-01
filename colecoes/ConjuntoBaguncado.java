package colecoes;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoBaguncado {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		HashSet conjunto = new HashSet();
		
		conjunto.add(1.2); //converte para o tipo primitivo para o seu wrapper (double -> Double)
		conjunto.add(true);
		conjunto.add("teste");
		conjunto.add(1);
		conjunto.add('a');
		
		System.out.println("tamanho conjunto: "+conjunto.size());

		conjunto.add("teste");		
		System.out.println("tamanho conjunto: "+conjunto.size());
		
		System.out.println("tenta remover a palavra 'teste' "+conjunto.remove("teste"));
		System.out.println("tenra remover o caracter 'x' "+conjunto.remove("x"));
		
		System.out.println("tamanho conjunto: "+conjunto.size());
		
		System.out.println("ve se dentro do conjunto tem o caracter 'a' "+conjunto.contains('a'));
		System.out.println("ve se dentro do conjunto tem o caracter 'A' "+conjunto.contains('A'));
		
		Set numeros = new HashSet();
		numeros.add(1);
		numeros.add(2);
		numeros.add(3);
		
		System.out.println(numeros);
		System.out.println(conjunto);
		
		//conjunto.addAll(numeros); //união entre dois conjuntos
		conjunto.retainAll(numeros); //intersecção entre dois conjuntos
		
		conjunto.clear();
		System.out.println(conjunto);
	}
}
