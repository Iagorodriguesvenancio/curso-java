package classe.Data;

public class DataTeste {
	public static void main(String[] args) {
		Data b = new Data();
		Data a = new Data(2,7,2009);
		
		System.out.print(b.obterDataFormatada());
		System.out.print(a.obterDataFormatada());
		b.imprimirData();
		a.imprimirData();
		
	}
}
