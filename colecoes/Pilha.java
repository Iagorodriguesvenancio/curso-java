package colecoes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {
	public static void main(String[] args) {
		Deque<String> livros = new ArrayDeque<>();
		
		livros.add("Dracula");
		livros.push("iliada");
		livros.push("maus");
		livros.push("declinio de um homen");
		
		System.out.println(livros.peek());
		System.out.println(livros.element());
		
		System.out.println(livros.poll());
		System.out.println(livros.remove());
		System.out.println(livros.pop());
		
		
		//livros.size();
		//livros.clear();
		//livros.contains();
	}
}
