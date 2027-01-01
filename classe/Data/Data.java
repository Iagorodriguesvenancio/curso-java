package classe.Data;

public class Data {
	
	int dia;
	int mes;
	int ano;
	
	 Data(int dia,int mes,int ano){
		this.dia = dia;
		this.mes = mes;
		this.ano = ano;
	}
	
	 Data(){
		this(1,1,1970);
	}
	
	void imprimirData() {
		System.out.print(obterDataFormatada());
	}
	
	String obterDataFormatada(){
		String formatada = String.format("%d/%d/%d\n", dia,mes,ano);
		return formatada;
	}
}
