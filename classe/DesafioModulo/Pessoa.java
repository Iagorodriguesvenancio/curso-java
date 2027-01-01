package classe.DesafioModulo;

public class Pessoa {
	String nome;
	double peso;
	
	Pessoa(String nome,double peso){
		this.nome = nome;
		this.peso = peso;
	}
	
	String Comer(Comida c){
		if(c != null) {
			this.peso += c.peso;			
			return String.format("apos o %s comer ela ficou com %f e antes tinha %f",this.nome,this.peso,this.peso-c.peso);
		}else {
			return "comida invalida";
		}
	}
	
}
