package desafio1_gft;

public class Casa extends Imovel {

	public Casa(String endereco, int numero, boolean alugado, int aluguel, Proprietario proprietario) {
		super(endereco, numero, alugado, aluguel, proprietario);
		// TODO Auto-generated constructor stub
	}
	
	 @Override
	    public boolean estaAlugado() {
	        return alugado;
	    }
	 
	 public String mensagemAlugado() {
	        return estaAlugado() ? "A casa está alugada" : "A casa está disponível";
	    }
}
