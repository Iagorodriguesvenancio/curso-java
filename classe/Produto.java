package classe;

public class Produto {
	
	String nome;
	double preco;
	static double desconto = 0.25;
	
	
	Produto(String nome, double preco){
		this.nome = nome;
		this.preco = preco;
	}
	
	Produto(){
		
	}
	
	String listarInformações() {
		return String.format("nome: %s preço:%f",nome,preco );
	}
	
	//pode existem os metodos com mesmos nomes, mas eles tem que ter parametros diferentes
	double precoDesconto( ) {
		return preco * (1-desconto); 
	}
	
	double precoDesconto( double descontoGerente ) {
		return preco * (1-(desconto+descontoGerente)); 
	}
	
}

