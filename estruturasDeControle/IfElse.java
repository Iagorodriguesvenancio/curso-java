package estruturasDeControle;

import javax.swing.JOptionPane;

public class IfElse {
	public static void main(String[] args) {
		String valor = JOptionPane.showInputDialog("digite um numero");
		
		int numero = Integer.parseInt(valor);

		if(numero%2==0) {
			JOptionPane.showConfirmDialog(null, valor +" é par");
		}else {
			JOptionPane.showConfirmDialog(null,valor + " é impar");
		}
	}
}
