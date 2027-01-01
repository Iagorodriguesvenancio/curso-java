package colecoes;

import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class ConjuntoComportado {
	public static void main(String[] args) {
		
		//<><> generics -> permite so um tipo
		//Set <String> lista = new HashSet<>();//obriga os dados serem strings
		SortedSet <String> lista = new TreeSet<>();
		lista.add("carlos");
		lista.add("ana");
		lista.add("lucas");
		lista.add("pedro");
		System.out.println(lista);
		
		for(String candidato:lista) {
			System.out.println(candidato);
		}

		Set <Integer> nums = new HashSet<>();//obriga os dados serem strings
		nums.add(5);
		nums.add(1);
		nums.add(4);
		nums.add(6);
		
		System.out.println(nums);
		for(int n: nums) {
			System.out.println(n);
		}
		
	}
}
