package classe;

public class ProdutoTeste {
	public static void main(String[] args) {
		Produto p1 = new Produto("notebook",4356.89);
		Produto p2 = new Produto("cubo magico",20);
		
		Produto.desconto = 0.50;
		
		System.out.printf("%s: preço:%f  \n",p1.nome,p1.precoDesconto());
		System.out.printf("%s: preço:%f \n",p2.nome,p2.precoDesconto(0.1));
	}
}
