package desafio1_gft;

public class Apartamento extends Imovel {
	
	private int condominio;

	public Apartamento(String endereco, int numero, boolean alugado, int aluguel, Proprietario proprietario, int condominio) {
		super(endereco, numero, alugado, aluguel, proprietario);
		this.condominio = condominio;
		// TODO Auto-generated constructor stub
	}

	@Override
	public Integer calcularAluguel(int meses) {
		 return (aluguel + condominio) * meses;
		
	}
	
	 @Override
	    public boolean estaAlugado() {
	        return alugado;
	    }
	 
	 public String mensagemAlugado() {
	        return estaAlugado() 
	            ? "O apartamento de número " + numero + " está alugado"
	            : "O apartamento de número " + numero + " está disponível";
	    }
	 
	 @Override
	 public String toString() {
	     return super.toString() + 
	            "\nCondomínio: R$ " + condominio;
	 }

}
