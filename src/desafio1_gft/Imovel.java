package desafio1_gft;

public abstract class Imovel {

	protected String endereco;
	protected int numero;
	protected boolean alugado; 
	protected int aluguel;
	private Proprietario proprietario;
	
	public Imovel(String endereco, int numero, boolean alugado, int aluguel, Proprietario proprietario) {
		super();
		this.endereco = endereco;
		this.numero = numero;
		this.alugado = alugado;
		this.aluguel = aluguel;
		this.proprietario = proprietario;
	}

	 public abstract boolean estaAlugado();
	 
	 public abstract String mensagemAlugado();
	 
	 
	 public void alugar() {
	        alugado = true;
	    }

	 
	 public void disponibilizar() {
	        alugado = false;
	    }
	
	public String contatoProprietario() {
		return proprietario.getTelefone();
	}
	
	 public Integer calcularAluguel(int meses) {
		 return (aluguel * meses);
	 }
	 
	
	public Proprietario getProprietario() {
        return proprietario;
    }
	
	public void setProprietario(Proprietario p) {
		this.proprietario = p; 
		}
	
	public String toString() {
	    return "Endereço: " + endereco + 
	           "\nNúmero: " + numero + 
	           "\nStatus: " + (alugado ? "Alugado" : "Disponível") +
	           "\nAluguel mensal: R$ " + aluguel +
	           "\nContato do proprietário: " + proprietario.getNome() +
	           " (" + proprietario.getTelefone() + ")";
	}
	
}
