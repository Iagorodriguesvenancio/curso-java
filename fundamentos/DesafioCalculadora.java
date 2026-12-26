package fundamentos;

import javax.swing.JOptionPane;

public class DesafioCalculadora {
	public static void main(String[] args) {
		// Ler o primeiro numero, o segundo, o operador 
		double n1 = Double.parseDouble(
				JOptionPane.showInputDialog(null, "digite o primeiro numero")
				.replace(",", "."));
		
		double n2 = Double.parseDouble(
				JOptionPane.showInputDialog(null, "digite o segundo numero")
				.replace(",", "."));
	
		String operador = JOptionPane.showInputDialog(null,"digite o operador matemetico( + , - , / , x )");
		
		Double resultado;
		
		resultado = operador.equals("+")? n1+n2 : 
					operador.equals("-")? n1-n2:
					operador.equals("/")? n1/n2:
					operador.toLowerCase().equals("x")? n1*n2:0.0;
		
		String resultadoFinal = resultado == 0.0 ? "não foi possível realizar a conta": String.valueOf(resultado);
		JOptionPane.showConfirmDialog(null, resultadoFinal);
	}
}
