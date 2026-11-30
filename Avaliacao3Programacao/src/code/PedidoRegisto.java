
package code;

public class PedidoRegisto {

	private Utilizador utilizador;
	private boolean aprovado;
	private boolean tratado;

	public PedidoRegisto(Utilizador aUtilizador) {

		utilizador = aUtilizador;
		aprovado = false;
		tratado = false;

	}

	public Utilizador getUtilizador() {
		return utilizador;
	}

	public boolean getAprovado() {
		return aprovado;
	}

	public void setAprovado(boolean aAprovado) {
		aprovado = aAprovado;
	}

	public boolean getTratado() {
		return tratado;
	}

	public void setTratado(boolean aTratado) {
		tratado = aTratado;
	}
}
