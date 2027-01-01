package classe.DesafioModulo;

public class Jantar {
	public static void main(String[] args) {
		Pessoa p1 = new Pessoa("carlos alberto", 65.6);
		Pessoa p2 = new Pessoa("roberto carlos", 120.5);
		
		Comida c1 = new Comida("porção de batata frita", 1.0);
		Comida c2 = new Comida("meia porção de batata frita", 0.5);
		
		System.out.println(p1.Comer(c1));
		System.out.println(p1.Comer(c2));
		System.out.println(p1.peso);
		
		System.out.println(p2.Comer(c1));
		System.out.println(p2.Comer(c2));
		System.out.println(p2.peso);
		
		System.out.println(p2.Comer(null));
	}
}
