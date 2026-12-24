package code;

// R11 Reagente quimico introduzido pelo tecnico
public class Reagente {

	private String nome;

	public Reagente(String aNome) {

		nome = aNome;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String aNome) {
		nome = aNome;
	}
}
