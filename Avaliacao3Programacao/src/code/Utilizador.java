package code;

public class Utilizador {
	private String username;
	private String password;
	private String nome;
	private boolean estado; // Ativo - 1 | Inativo - 0
	private String email;
	private String tipo;

	public Utilizador(String aUsername, String aPassword, String aNome, boolean aEstado, String aEmail, String aTipo) {

		username = aUsername;
		password = aPassword;
		nome = aNome;
		estado = aEstado;
		email = aEmail;
		tipo = aTipo;
	
	}
	
	// Requisito 4 - O utilizador pode alterar todos os seus dados
	public String getUsername() {
		return username;
	}

	public void setUsername(String aUsername) {
		username = aUsername;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String aPassword) {
		password = aPassword;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String aNome) {
		nome = aNome;
	}

	public boolean getEstado() {
		return estado;
	}

	public void setEstado(boolean aEstado) {
		estado = aEstado;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String aEmail) {
		email = aEmail;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String aTipo) {
		tipo = aTipo;
	}
}

