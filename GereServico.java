package code;

import java.util.Enumeration;
import java.util.Vector;

public class GereServico {

	private Vector<Teste> testes;
	private Vector<Reagente> reagentes;
	private Vector<Fornecedor> fornecedores;
	private Vector<Servico> servicos;

	public GereServico() {

		testes = new Vector<Teste>();
		reagentes = new Vector<Reagente>();
		fornecedores = new Vector<Fornecedor>();
		servicos = new Vector<Servico>();
	}

	// R11 e R22 Inserir teste

	public boolean adicionarTeste(Teste aTeste) {

		if (procurarTeste(aTeste.getCodigo()) != null) {
			return false;
		}

		testes.add(aTeste);

		return true;
	}

	public Teste procurarTeste(String aCodigo) {

		Enumeration<Teste> enumeracao = testes.elements();

		while (enumeracao.hasMoreElements()) {

			Teste teste = enumeracao.nextElement();

			if (teste.getCodigo().equalsIgnoreCase(aCodigo)) {
				return teste;
			}
		}

		return null;
	}

	// R11 Inserir reagente quimico
	public boolean adicionarReagente(Reagente aReagente) {

		Enumeration<Reagente> enumeracao = reagentes.elements();

		while (enumeracao.hasMoreElements()) {

			if (enumeracao.nextElement().getNome().equalsIgnoreCase(aReagente.getNome())) {
				return false;
			}
		}

		reagentes.add(aReagente);

		return true;
	}

	// R11 Inserir fornecedor
	public boolean adicionarFornecedor(Fornecedor aFornecedor) {

		Enumeration<Fornecedor> enumeracao = fornecedores.elements();

		while (enumeracao.hasMoreElements()) {

			if (enumeracao.nextElement().getNome().equalsIgnoreCase(aFornecedor.getNome())) {
				return false;
			}
		}

		fornecedores.add(aFornecedor);

		return true;
	}

	public Vector<Teste> getTestes() {
		return testes;
	}

	public Vector<Reagente> getReagentes() {
		return reagentes;
	}

	// R12 e R16 Pedido de servico reazliado pelo o utente
	public void adicionarServico(Servico aServico) {
		servicos.add(aServico);
	}

	// R13 Administrador gere todos os servicos
	public Vector<Servico> getServicos() {
		return servicos;
	}

	// R14 Somente os servicos do tecnico podem ser geridos por eles
	public Vector<Servico> getServicosTecnico(Tecnico aTecnico) {

		Vector<Servico> resultado = new Vector<Servico>();

		Enumeration<Servico> enumeracao = servicos.elements();

		while (enumeracao.hasMoreElements()) {

			Servico servico = enumeracao.nextElement();

			if (servico.getTecnico() == aTecnico) {
				resultado.add(servico);
			}
		}

		return resultado;
	}

	// R15 Os utentes so podem gerir os servicos deles
	public Vector<Servico> getServicosUtente(Utente aUtente) {

		Vector<Servico> resultado = new Vector<Servico>();

		Enumeration<Servico> enumeracao = servicos.elements();

		while (enumeracao.hasMoreElements()) {

			Servico servico = enumeracao.nextElement();

			if (servico.getUtente() == aUtente) {
				resultado.add(servico);
			}
		}

		return resultado;
	}

	// R10, R17 e R21b)  Aprovacao dos pedidos: aceite

	public boolean aprovarServico(Servico aServico) {

		if (aServico != null && aServico.getEstado().equals("SOLICITADO")) {

			aServico.setEstado("ACEITE");

			return true;
		}

		return false;
	}

	// R10, R17 e R21c) Rejeicao dos pedidos: anulado
	public boolean rejeitarServico(Servico aServico) {

		if (aServico != null && aServico.getEstado().equals("SOLICITADO")) {

			aServico.setEstado("ANULADO");

			return true;
		}

		return false;
	}

	// R18 Nomear o tecnico responsavel apos a aprovacao
	public boolean nomearTecnico(Servico aServico, Tecnico aTecnico) {

		if (aServico != null && aTecnico != null && aServico.getEstado().equals("ACEITE")
				&& aServico.getTecnico() == null) {

			aServico.setTecnico(aTecnico);

			return true;
		}

		return false;
	}

	// R21d) O tecnico responsavel processa o pedido como: tratado
	public boolean tratarServico(Servico aServico) {

		if (aServico != null && aServico.getEstado().equals("ACEITE")) {

			aServico.setEstado("TRATADO");

			return true;
		}

		return false;
	}

	// R19 e R21e) Quando o tecnico filiza o pedido: finalizado
	public boolean finalizarServico(Servico aServico, double aValorTotal) {

		if (aServico != null && aServico.getEstado().equals("TRATADO") && aValorTotal >= 0) {

			aServico.setValorTotal(aValorTotal);
			aServico.setEstado("FINALIZADO");

			return true;
		}

		return false;
	}
}
