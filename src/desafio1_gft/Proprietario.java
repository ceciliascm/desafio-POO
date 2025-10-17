package desafio1_gft;

public class Proprietario {
	
	private String nome;
	private String telefone;
	private String CPF;

	public Proprietario(String nome, String telefone, String CPF) {
		super();
		this.nome = nome;
		this.telefone = telefone;
		this.CPF = CPF;
	}


	// getters e setters
	public String getNome() {
		return nome;
	}
	
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	
	public String getTelefone() {
		return telefone;
	}
	
	
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
	
	public String getCPF() {
		return CPF;
	}
	
	
	public void setCPF(String cPF) {
		CPF = cPF;
	}
	
}
