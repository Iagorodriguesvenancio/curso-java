package classe.AreaCircuferencia;

public class AreaCircuferencia {
	double raio;
	final static double PI = 3.14;
	
	public AreaCircuferencia(double raioInicial) {
		raio = raioInicial;
	}
	
	double calcularArea(){
		return Math.pow(raio, 2)*PI;
	}

	static double calcularArea(double raio) {
		return Math.pow(raio, 2)*PI;
	}
}
