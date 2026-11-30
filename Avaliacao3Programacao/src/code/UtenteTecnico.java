package code;

public abstract class UtenteTecnico extends Utilizador {

	private String nif;
	private String morada;
	private String contactoTelefonico;

	public UtenteTecnico(String aUsername, String aPassword, String aNome, boolean aEstado, String aEmail, String aTipo,
			String aNif, String aMorada, String aContactoTelefonico) {

		super(aUsername, aPassword, aNome, aEstado, aEmail, aTipo);

		nif = aNif;
		morada = aMorada;
		contactoTelefonico = aContactoTelefonico;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String aNif) {
		nif = aNif;
	}

	public String getMorada() {
		return morada;
	}

	public void setMorada(String aMorada) {
		morada = aMorada;
	}

	public String getContactoTelefonico() {
		return contactoTelefonico;
	}

	public void setContactoTelefonico(String aContactoTelefonico) {
		contactoTelefonico = aContactoTelefonico;
	}
}