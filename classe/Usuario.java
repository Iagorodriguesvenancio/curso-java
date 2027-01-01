package classe;

public class Usuario {
	String nome,email;
	
	Usuario(String nome, String email){
		this.nome = nome;
		this.email = email;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof Usuario) {			
			Usuario outro = (Usuario) obj;
			
			boolean emailIgual = this.email.equals(outro.email);
			boolean nomeIgual = this.nome.equals(outro.nome);
			
			return emailIgual && nomeIgual ;
			
			//hashcode sera abordado em outro aula
		}else {
			return false;
		}
		
		
	}
}
