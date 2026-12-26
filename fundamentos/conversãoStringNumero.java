package fundamentos;

import javax.swing.JOptionPane;

public class conversãoStringNumero {
	public static void main(String[] args) {
		double resultado,numero1,numero2;
		String valor1 = JOptionPane.showInputDialog("digite o primeiro numero");
		String valor2 = JOptionPane.showInputDialog("digite o segundo numero");
		String operador = JOptionPane.showInputDialog("digite o operador(+,-,*,/)");
		
		numero1 = Double.parseDouble(valor1);
		numero2 = Double.parseDouble(valor2);
		
		switch (operador) {
		case "+": {
			resultado = numero1 + numero2;
			 break;
		}
		
		case "-":{
			resultado = numero1 - numero2;
			break;
		}
		
		case "*":{
			resultado = numero1 * numero2;
			break;
		}
		
		case "/":{
			resultado = numero1 / numero2;
			break;
		}
		default:
			throw new IllegalArgumentException("não é um operador matematico: " + operador);
		}
		
		JOptionPane.showConfirmDialog(null, "resultado:" + resultado);
	}
}
