package classe;

public class ValorNull {
	public static void main(String[] args) {
		String s1 = "";
		System.out.println(s1.concat("!!!!!!!!!!!!!!"));
		
		Produto p1 = Math.random() > 0.5? new Produto() : null;
		if(p1 != null) {			
			p1.nome = "o";
		}
		
		String s2 = Math.random() > 0.5? "opa" : null;
		if(s2 != null) {			
			System.out.println(s2.concat("?????????"));
		}
	}
}
