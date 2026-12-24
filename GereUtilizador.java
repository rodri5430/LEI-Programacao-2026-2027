
package code;

import java.util.Enumeration;
import java.util.Vector;

public class GereUtilizador {

	private Vector<Utilizador> utilizadores;
	private Vector<PedidoRegisto> pedidosRegisto;

	public GereUtilizador() {

		utilizadores = new Vector<Utilizador>();
		pedidosRegisto = new Vector<PedidoRegisto>();

	}

	public boolean adicionarUtilizador(Utilizador aUtilizador) {

		Enumeration<Utilizador> enumeracao = utilizadores.elements();

		while (enumeracao.hasMoreElements()) {

			Utilizador utilizador = enumeracao.nextElement();

			// Verificar username repetido
			if (utilizador.getUsername().equalsIgnoreCase(aUtilizador.getUsername())) {
				return false;
			}

			// Verificar email repetido
			if (utilizador.getEmail().equalsIgnoreCase(aUtilizador.getEmail())) {
				return false;
			}

			// Verificar NIF e contacto telefónico
			if (utilizador instanceof UtenteTecnico existente && aUtilizador instanceof UtenteTecnico novo) {

				if (existente.getNif().equals(novo.getNif())) {
					return false;
				}

				if (existente.getContactoTelefonico().equals(novo.getContactoTelefonico())) {
					return false;
				}
			}
		}

		utilizadores.add(aUtilizador);

		return true;
	}

	public boolean existemUtilizadores() {

		return !utilizadores.isEmpty();

	}

	public boolean criarAdministradorInicial(Administrador aAdministrador) {

		if (!existemUtilizadores()) {

			utilizadores.add(aAdministrador);

			return true;
		}

		return false;
	}

	public Utilizador autenticar(String aUsername, String aPassword) {

		Enumeration<Utilizador> enumeracao = utilizadores.elements();

		while (enumeracao.hasMoreElements()) {

			Utilizador utilizador = enumeracao.nextElement();

			if (utilizador.getUsername().equalsIgnoreCase(aUsername)) {

				if (utilizador.getPassword().equals(aPassword) && utilizador.getEstado()) {

					return utilizador;

				}

				return null;
			}
		}

		return null;
	}

	// Pedidos

	public void adicionarPedidoRegisto(PedidoRegisto aPedido) {
		pedidosRegisto.add(aPedido);
	}

	public Vector<PedidoRegisto> getPedidosRegisto() {
		return pedidosRegisto;
	}

	public boolean aprovarPedidoRegisto(PedidoRegisto aPedido) {

		if (aPedido != null && !aPedido.getTratado()) {

			if (adicionarUtilizador(aPedido.getUtilizador())) {

				aPedido.setAprovado(true);
				aPedido.setTratado(true);

				return true;
			}
		}

		return false;
	}

	public boolean rejeitarPedidoRegisto(PedidoRegisto aPedido) {

		if (aPedido != null && !aPedido.getTratado()) {

			aPedido.setAprovado(false);
			aPedido.setTratado(true);

			return true;
		}

		return false;
	}

	// R18 Os tecnicos ativos que podem ser nomeados
	public Vector<Tecnico> getTecnicos() {

		Vector<Tecnico> tecnicos = new Vector<Tecnico>();

		Enumeration<Utilizador> enumeracao = utilizadores.elements();

		while (enumeracao.hasMoreElements()) {

			Utilizador utilizador = enumeracao.nextElement();

			if (utilizador instanceof Tecnico && utilizador.getEstado()) {
				tecnicos.add((Tecnico) utilizador);
			}
		}

		return tecnicos;
	}

}
