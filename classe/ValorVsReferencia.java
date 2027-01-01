package classe;

public class ValorVsReferencia {
	public static void main(String[] args) {
		double a = 2;
		double b = a; //atribuição por valor(tipos primitivos)
		
		a++;
		b--;
		
		System.out.println("a:" + a + " b:" + b);
		
		Produto d1 = new Produto("cubo magico", 20);
		Produto d2 = d1; // atribuição por referencia (objetos)
		
		d2.nome = "urso de pelucia";
		
		System.out.println(d1.listarInformações());
		System.out.println(d2.listarInformações());
		
		EsvaziarProduto(d2);
		System.out.println(d1.listarInformações());
		System.out.println(d2.listarInformações());
		
	}
	
	static void EsvaziarProduto(Produto p) {
		p.nome = "";
		p.preco = 0.0;
	}
}
