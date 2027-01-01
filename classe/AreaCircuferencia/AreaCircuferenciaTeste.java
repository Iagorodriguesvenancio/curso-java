package classe.AreaCircuferencia;

public class AreaCircuferenciaTeste {
	public static void main(String[] args) {
		AreaCircuferencia r1 = new AreaCircuferencia(5.6);
		
		System.out.println(r1.calcularArea());
		System.out.print(AreaCircuferencia.calcularArea(5.6));
	}
	
}
