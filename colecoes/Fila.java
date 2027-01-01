package colecoes;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {
	public static void main(String[] args) {
		Queue<String> fila = new LinkedList<>();
		
		//ambos adicionam elementos na lsita
		fila.add("Ana"); // lanca uma exceção caso fila esteja cheia
		fila.offer("Bia"); // retorna false se a fila estiver cheia
		fila.offer("Carlos");
		fila.offer("Daniel");
		
		//peek e element -> pegar o proximo elemto da fila sem tira nada da fila
		//diferenca de comportamento ocorre quando a fila esta vazia
		System.out.println("peelk: "+fila.peek()); // retorna null
		System.out.println("peelk: "+fila.peek());
		System.out.println("element: "+fila.element()); // Lança uma exceção
		System.out.println("element: "+fila.element());
		
		//tiram o proximo elemento da fila removendo o elemento
		//a diferença de comportamento ocorre quando a fila esta vazia
		System.out.println("poll: "+fila.poll()); // retorna null
		System.out.println("poll: "+fila.poll());
		System.out.println("remove: "+fila.remove()); // Lanca uma exceção 

		//fila.seze()
		//fila.clear()
		//fila.isEmpty()
		//fila.contains()
	}
}
