package code;

import java.util.Vector;

public class Servico {

	// R20 Codigo unico gerado de forma sequencial
	private static int proximoCodigo = 1;

	// R19 Codigo, lista de testes, valor total, estado e descricao
	private int codigo;
	private Vector<TesteServico> testes;
	private double valorTotal;
	private String estado; // R21 Todos os estados possiveis SOLICITADO | ACEITE | ANULADO | TRATADO | FINALIZADO
	private String descricao;

	private Utente utente;
	// R18 Tecnico responsavel pelo servico
	private Tecnico tecnico;

	public Servico(Utente aUtente, Vector<TesteServico> aTestes, String aDescricao) {

		// R20 Atribuir o proximo codigo
		codigo = proximoCodigo++;
		utente = aUtente;
		testes = aTestes;
		descricao = aDescricao;
		// R21a) Primeiro estado ou estado inicial como: solicitado
		estado = "SOLICITADO";
		valorTotal = 0;
		tecnico = null;
	}

	public int getCodigo() {
		return codigo;
	}

	public Vector<TesteServico> getTestes() {
		return testes;
	}

	public double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(double aValorTotal) {
		valorTotal = aValorTotal;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String aEstado) {
		estado = aEstado;
	}

	public String getDescricao() {
		return descricao;
	}

	public Utente getUtente() {
		return utente;
	}

	public Tecnico getTecnico() {
		return tecnico;
	}

	public void setTecnico(Tecnico aTecnico) {
		tecnico = aTecnico;
	}
}
