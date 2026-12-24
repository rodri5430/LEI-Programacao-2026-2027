package code;

import java.util.Vector;

// R23 - Dados registados pelo tecnico para cada teste de um servico
public class TesteServico {

	private Teste teste;
	private String analista;
	private String director;
	private String anticorpo; // IgA, IgG ou IgM
	private String laboratorio;
	private Vector<Reagente> reagentes;
	private int numeroRepeticoes;

	public TesteServico(Teste aTeste) {

		teste = aTeste;
		reagentes = new Vector<Reagente>();
	}

	public Teste getTeste() {
		return teste;
	}

	public String getAnalista() {
		return analista;
	}

	public void setAnalista(String aAnalista) {
		analista = aAnalista;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String aDirector) {
		director = aDirector;
	}

	public String getAnticorpo() {
		return anticorpo;
	}

	public void setAnticorpo(String aAnticorpo) {
		anticorpo = aAnticorpo;
	}

	public String getLaboratorio() {
		return laboratorio;
	}

	public void setLaboratorio(String aLaboratorio) {
		laboratorio = aLaboratorio;
	}

	public Vector<Reagente> getReagentes() {
		return reagentes;
	}

	public void adicionarReagente(Reagente aReagente) {
		reagentes.add(aReagente);
	}

	public int getNumeroRepeticoes() {
		return numeroRepeticoes;
	}

	public void setNumeroRepeticoes(int aNumeroRepeticoes) {
		numeroRepeticoes = aNumeroRepeticoes;
	}
}
