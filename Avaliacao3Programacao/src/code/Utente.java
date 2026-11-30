package code;

public class Utente extends UtenteTecnico {

	public Utente(String aUsername, String aPassword, String aNome, boolean aEstado, String aEmail, String aTipo,
			String aNif, String aMorada, String aContactoTelefonico) {

		super(aUsername, aPassword, aNome, aEstado, aEmail, aTipo, aNif, aMorada, aContactoTelefonico);
	}
}