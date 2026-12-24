package code;

// R11 e R22 Teste introduzido pelo tecnico, com codigo e descricao
public class Teste {

	private String codigo;
	private String descricao;

	public Teste(String aCodigo, String aDescricao) {

		codigo = aCodigo;
		descricao = aDescricao;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String aCodigo) {
		codigo = aCodigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String aDescricao) {
		descricao = aDescricao;
	}
}
