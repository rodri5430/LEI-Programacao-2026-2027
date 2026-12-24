
package code;

import java.util.Scanner;
import java.util.Enumeration;
import java.util.Vector;

public class Principal {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		GereUtilizador gestor = new GereUtilizador();
		// R11 a R23 - Gestor dos servicos, testes, reagentes e fornecedores
		GereServico gestorServicos = new GereServico();

		int opcao;

		do {

			// R7 - Criar o primeiro administrador
			if (!gestor.existemUtilizadores()) {
				criarAdministradorInicial(scanner, gestor);
			}

			opcao = mostrarMenuInicial(scanner);

			switch (opcao) {

			case 1:
				iniciarSessao(scanner, gestor, gestorServicos);
				break;

			case 2:
				pedirRegisto(scanner, gestor);
				break;

			case 3:
				System.out.println("A encerrar a aplicacao...");
				break;

			default:
				System.out.println("Opcao invalida.");
			}

		} while (opcao != 3);

		scanner.close();
	}

	// Criar o primeiro administrador

	public static void criarAdministradorInicial(Scanner aScanner, GereUtilizador aGestor) {

		System.out.println("Nao existem utilizadores registados.");
		System.out.println("Criar primeiro administrador:");

		System.out.print("Username: ");
		String username = aScanner.nextLine();

		System.out.print("Password: ");
		String password = aScanner.nextLine();

		System.out.print("Nome: ");
		String nome = aScanner.nextLine();

		System.out.print("Email: ");
		String email = aScanner.nextLine();

		Administrador administrador = new Administrador(username, password, nome, true, email, "ADMINISTRADOR");

		if (aGestor.criarAdministradorInicial(administrador)) {
			System.out.println("Administrador criado com sucesso!");
		}
	}

	// Mostrar menu inicial

	public static int mostrarMenuInicial(Scanner aScanner) {

		System.out.println("\n===== MENU INICIAL =====");
		System.out.println("1 - Iniciar sessao");
		System.out.println("2 - Fazer pedido de registo");
		System.out.println("3 - Sair");

		System.out.print("Escolha uma opcao: ");
		int opcao = aScanner.nextInt();
		aScanner.nextLine();

		return opcao;
	}

	// Iniciar sessao

	public static void iniciarSessao(Scanner aScanner, GereUtilizador aGestor, GereServico aGestorServicos) {

		System.out.println("\n===== LOGIN =====");

		Utilizador utilizadorAutenticado = null;

		while (utilizadorAutenticado == null) {

			System.out.print("Username: ");
			String usernameLogin = aScanner.nextLine();

			System.out.print("Password: ");
			String passwordLogin = aScanner.nextLine();

			utilizadorAutenticado = aGestor.autenticar(usernameLogin, passwordLogin);

			if (utilizadorAutenticado == null) {
				System.out.println("Dados incorretos ou utilizador inativo.");
			}
		}

		// R8 - Boas-vindas

		System.out.println("\nBem-vindo " + utilizadorAutenticado.getNome());

		if (utilizadorAutenticado instanceof Administrador) {
			menuAdministrador(aScanner, aGestor, aGestorServicos);
		} else if (utilizadorAutenticado instanceof Tecnico) {
			menuTecnico(aScanner, aGestorServicos, (Tecnico) utilizadorAutenticado);
		} else {
			menuUtente(aScanner, aGestorServicos, (Utente) utilizadorAutenticado);
		}

		// R9 - Despedida

		System.out.println("\nAdeus " + utilizadorAutenticado.getNome());
	}

	// Menu do administrador

	public static void menuAdministrador(Scanner aScanner, GereUtilizador aGestor, GereServico aGestorServicos) {

		int opcaoAdmin = 0;

		while (opcaoAdmin != 5) {

			System.out.println("\n===== MENU ADMINISTRADOR =====");
			System.out.println("1 - Gerir pedidos de registo");
			System.out.println("2 - Ver todos os servicos");
			System.out.println("3 - Aprovar ou rejeitar pedidos de servico");
			System.out.println("4 - Nomear tecnico responsavel");
			System.out.println("5 - Terminar sessao");

			System.out.print("Escolha uma opcao: ");
			opcaoAdmin = aScanner.nextInt();
			aScanner.nextLine();

			switch (opcaoAdmin) {

			case 1:
				gerirPedidosRegisto(aScanner, aGestor);
				break;

			case 2:
				// R13 - O administrador ve todos os servicos
				listarServicos(aGestorServicos.getServicos());
				break;

			case 3:
				// R17 - Aprovar ou rejeitar pedidos
				decidirPedidoServico(aScanner, aGestorServicos);
				break;

			case 4:
				// R18 - Nomear tecnico responsavel
				nomearTecnico(aScanner, aGestor, aGestorServicos);
				break;

			case 5:
				System.out.println("A terminar sessao...");
				break;

			default:
				System.out.println("Opcao invalida.");
			}
		}
	}

	// Gerir pedidos de registo

	public static void gerirPedidosRegisto(Scanner aScanner, GereUtilizador aGestor) {

		System.out.println("\n===== PEDIDOS DE REGISTO PENDENTES =====");

		Vector<PedidoRegisto> pedidosPendentes = new Vector<PedidoRegisto>();

		Enumeration<PedidoRegisto> enumeracao = aGestor.getPedidosRegisto().elements();

		int contador = 1;

		while (enumeracao.hasMoreElements()) {

			PedidoRegisto pedido = enumeracao.nextElement();

			if (!pedido.getTratado()) {

				pedidosPendentes.add(pedido);

				System.out.println("\nPedido " + contador);
				System.out.println("Username: " + pedido.getUtilizador().getUsername());
				System.out.println("Nome: " + pedido.getUtilizador().getNome());
				System.out.println("Email: " + pedido.getUtilizador().getEmail());

				contador++;
			}
		}

		if (pedidosPendentes.isEmpty()) {

			System.out.println("Nao existem pedidos pendentes.");

		} else {

			System.out.print("\nEscolha o numero do pedido: ");
			int numeroPedido = aScanner.nextInt();
			aScanner.nextLine();

			if (numeroPedido >= 1 && numeroPedido <= pedidosPendentes.size()) {

				PedidoRegisto pedidoEscolhido = pedidosPendentes.elementAt(numeroPedido - 1);

				System.out.println("\n1 - Aprovar");
				System.out.println("2 - Rejeitar");

				System.out.print("Escolha uma opcao: ");
				int decisao = aScanner.nextInt();
				aScanner.nextLine();

				if (decisao == 1) {

					if (aGestor.aprovarPedidoRegisto(pedidoEscolhido)) {
						System.out.println("Pedido aprovado com sucesso!");
					} else {
						System.out.println("Nao foi possivel aprovar o pedido. " + "Verifique se os dados ja existem.");
					}

				} else if (decisao == 2) {

					if (aGestor.rejeitarPedidoRegisto(pedidoEscolhido)) {
						System.out.println("Pedido rejeitado com sucesso!");
					} else {
						System.out.println("Nao foi possivel rejeitar o pedido.");
					}

				} else {
					System.out.println("Decisao invalida.");
				}

			} else {
				System.out.println("Numero de pedido invalido.");
			}
		}
	}

	// R12 e R15 - Menu do utente

	public static void menuUtente(Scanner aScanner, GereServico aGestorServicos, Utente aUtente) {

		int opcaoUtente = 0;

		while (opcaoUtente != 4) {

			System.out.println("\n===== MENU UTENTE =====");
			System.out.println("1 - Consultar os meus dados");
			System.out.println("2 - Pedir servico");
			System.out.println("3 - Ver os meus servicos");
			System.out.println("4 - Terminar sessao");

			System.out.print("Escolha uma opcao: ");
			opcaoUtente = aScanner.nextInt();
			aScanner.nextLine();

			switch (opcaoUtente) {

			case 1:
				mostrarDados(aUtente);
				break;

			case 2:
				// R12 e R16 - Pedir servico
				pedirServico(aScanner, aGestorServicos, aUtente);
				break;

			case 3:
				// R15 - Ver apenas os seus servicos
				listarServicos(aGestorServicos.getServicosUtente(aUtente));
				break;

			case 4:
				System.out.println("A terminar sessao...");
				break;

			default:
				System.out.println("Opcao invalida.");
			}
		}
	}

	// R11 e R14 - Menu do tecnico

	public static void menuTecnico(Scanner aScanner, GereServico aGestorServicos, Tecnico aTecnico) {

		int opcaoTecnico = 0;

		while (opcaoTecnico != 8) {

			System.out.println("\n===== MENU TECNICO =====");
			System.out.println("1 - Consultar os meus dados");
			System.out.println("2 - Inserir teste");
			System.out.println("3 - Inserir reagente quimico");
			System.out.println("4 - Inserir fornecedor");
			System.out.println("5 - Ver os meus servicos");
			System.out.println("6 - Processar servico");
			System.out.println("7 - Finalizar servico");
			System.out.println("8 - Terminar sessao");

			System.out.print("Escolha uma opcao: ");
			opcaoTecnico = aScanner.nextInt();
			aScanner.nextLine();

			switch (opcaoTecnico) {

			case 1:
				mostrarDados(aTecnico);
				break;

			case 2:
				// R11 - Inserir teste
				inserirTeste(aScanner, aGestorServicos);
				break;

			case 3:
				// R11 - Inserir reagente quimico
				inserirReagente(aScanner, aGestorServicos);
				break;

			case 4:
				// R11 - Inserir fornecedor
				inserirFornecedor(aScanner, aGestorServicos);
				break;

			case 5:
				// R14 - Ver apenas os seus servicos
				listarServicos(aGestorServicos.getServicosTecnico(aTecnico));
				break;

			case 6:
				// R14 e R23 - Processar um dos seus servicos
				processarServico(aScanner, aGestorServicos, aTecnico);
				break;

			case 7:
				// R14 e R21e) - Finalizar um dos seus servicos
				finalizarServico(aScanner, aGestorServicos, aTecnico);
				break;

			case 8:
				System.out.println("A terminar sessao...");
				break;

			default:
				System.out.println("Opcao invalida.");
			}
		}
	}

	public static void mostrarDados(Utilizador aUtilizador) {

		System.out.println("\nUsername: " + aUtilizador.getUsername());

		System.out.println("Nome: " + aUtilizador.getNome());

		System.out.println("Email: " + aUtilizador.getEmail());
	}

	// Fazer pedido de registo

	public static void pedirRegisto(Scanner aScanner, GereUtilizador aGestor) {

		System.out.println("\n===== NOVO REGISTO =====");

		System.out.print("Username: ");
		String novoUsername = aScanner.nextLine();

		System.out.print("Password: ");
		String novaPassword = aScanner.nextLine();

		System.out.print("Nome: ");
		String novoNome = aScanner.nextLine();

		System.out.print("Email: ");
		String novoEmail = aScanner.nextLine();

		System.out.print("NIF: ");
		String novoNif = aScanner.nextLine();

		System.out.print("Morada: ");
		String novaMorada = aScanner.nextLine();

		System.out.print("Contacto telefonico: ");
		String novoContacto = aScanner.nextLine();

		System.out.println("\nTipo de utilizador:");
		System.out.println("1 - Utente");
		System.out.println("2 - Tecnico");

		System.out.print("Escolha uma opcao: ");
		int tipo = aScanner.nextInt();
		aScanner.nextLine();

		UtenteTecnico novoUtilizador = null;

		if (tipo == 1) {

			novoUtilizador = new Utente(novoUsername, novaPassword, novoNome, true, novoEmail, "UTENTE", novoNif,
					novaMorada, novoContacto);

		} else if (tipo == 2) {

			novoUtilizador = new Tecnico(novoUsername, novaPassword, novoNome, true, novoEmail, "TECNICO", novoNif,
					novaMorada, novoContacto);
		}

		if (novoUtilizador != null) {

			PedidoRegisto pedido = new PedidoRegisto(novoUtilizador);

			aGestor.adicionarPedidoRegisto(pedido);

			System.out.println("Pedido enviado para aprovacao do administrador.");

		} else {

			System.out.println("Tipo de utilizador invalido.");
		}
	}

	// R11 e R22 - Inserir teste

	public static void inserirTeste(Scanner aScanner, GereServico aGestorServicos) {

		System.out.println("\n===== NOVO TESTE =====");

		System.out.print("Codigo: ");
		String codigo = aScanner.nextLine();

		System.out.print("Descricao: ");
		String descricao = aScanner.nextLine();

		if (aGestorServicos.adicionarTeste(new Teste(codigo, descricao))) {
			System.out.println("Teste inserido com sucesso!");
		} else {
			System.out.println("Ja existe um teste com esse codigo.");
		}
	}

	// R11 - Inserir reagente quimico
	public static void inserirReagente(Scanner aScanner, GereServico aGestorServicos) {

		System.out.println("\n===== NOVO REAGENTE QUIMICO =====");

		System.out.print("Nome: ");
		String nome = aScanner.nextLine();

		if (aGestorServicos.adicionarReagente(new Reagente(nome))) {
			System.out.println("Reagente inserido com sucesso!");
		} else {
			System.out.println("Ja existe um reagente com esse nome.");
		}
	}

	// R11 - Inserir fornecedor
	public static void inserirFornecedor(Scanner aScanner, GereServico aGestorServicos) {

		System.out.println("\n===== NOVO FORNECEDOR =====");

		System.out.print("Nome: ");
		String nome = aScanner.nextLine();

		if (aGestorServicos.adicionarFornecedor(new Fornecedor(nome))) {
			System.out.println("Fornecedor inserido com sucesso!");
		} else {
			System.out.println("Ja existe um fornecedor com esse nome.");
		}
	}

	// R12, R16, R19 e R22 - O utente indica os codigos dos testes e uma descricao

	public static void pedirServico(Scanner aScanner, GereServico aGestorServicos, Utente aUtente) {

		System.out.println("\n===== NOVO PEDIDO DE SERVICO =====");

		if (aGestorServicos.getTestes().isEmpty()) {
			System.out.println("Nao existem testes disponiveis.");
			return;
		}

		System.out.println("Testes disponiveis:");

		Enumeration<Teste> enumeracao = aGestorServicos.getTestes().elements();

		while (enumeracao.hasMoreElements()) {

			Teste teste = enumeracao.nextElement();

			System.out.println(teste.getCodigo() + " - " + teste.getDescricao());
		}

		Vector<TesteServico> testesPedidos = new Vector<TesteServico>();
		String codigo;

		do {

			System.out.print("Codigo do teste (vazio para terminar): ");
			codigo = aScanner.nextLine();

			if (!codigo.equals("")) {

				Teste teste = aGestorServicos.procurarTeste(codigo);

				if (teste == null) {
					System.out.println("Teste inexistente.");
				} else if (contemTeste(testesPedidos, teste)) {
					System.out.println("Esse teste ja foi adicionado.");
				} else {
					testesPedidos.add(new TesteServico(teste));
				}
			}

		} while (!codigo.equals(""));

		if (testesPedidos.isEmpty()) {
			System.out.println("Pedido sem testes. Nao foi registado.");
			return;
		}

		System.out.print("Descricao: ");
		String descricao = aScanner.nextLine();

		Servico servico = new Servico(aUtente, testesPedidos, descricao);

		aGestorServicos.adicionarServico(servico);

		System.out.println("Pedido registado com o codigo " + servico.getCodigo());
	}

	// R19 - Evitar testes repetidos na lista do servico
	public static boolean contemTeste(Vector<TesteServico> aTestes, Teste aTeste) {

		Enumeration<TesteServico> enumeracao = aTestes.elements();

		while (enumeracao.hasMoreElements()) {

			if (enumeracao.nextElement().getTeste() == aTeste) {
				return true;
			}
		}

		return false;
	}

	// R13, R14 e R15 - Apresentar servicos

	public static void listarServicos(Vector<Servico> aServicos) {

		System.out.println("\n===== SERVICOS =====");

		if (aServicos.isEmpty()) {
			System.out.println("Nao existem servicos.");
		}

		Enumeration<Servico> enumeracao = aServicos.elements();

		while (enumeracao.hasMoreElements()) {
			mostrarServico(enumeracao.nextElement());
		}
	}

	// R19 - Apresentar os dados de um servico
	public static void mostrarServico(Servico aServico) {

		System.out.println("\nCodigo: " + aServico.getCodigo());
		System.out.println("Utente: " + aServico.getUtente().getNome());
		System.out.println("Descricao: " + aServico.getDescricao());
		System.out.println("Estado: " + aServico.getEstado());

		if (aServico.getTecnico() != null) {
			System.out.println("Tecnico responsavel: " + aServico.getTecnico().getNome());
		}

		if (aServico.getEstado().equals("FINALIZADO")) {
			System.out.println("Valor total: " + aServico.getValorTotal());
		}

		Enumeration<TesteServico> enumeracao = aServico.getTestes().elements();

		while (enumeracao.hasMoreElements()) {

			TesteServico testeServico = enumeracao.nextElement();

			System.out.println("Teste: " + testeServico.getTeste().getCodigo() + " - "
					+ testeServico.getTeste().getDescricao());

			// Os dados do R23 so existem depois de o tecnico processar o servico
			if (testeServico.getAnalista() != null) {
				mostrarDadosTeste(testeServico);
			}
		}
	}

	// R23 - Apresentar os dados de um teste
	public static void mostrarDadosTeste(TesteServico aTesteServico) {

		System.out.println("  Analista: " + aTesteServico.getAnalista());
		System.out.println("  Director: " + aTesteServico.getDirector());
		System.out.println("  Anticorpo: " + aTesteServico.getAnticorpo());
		System.out.println("  Laboratorio: " + aTesteServico.getLaboratorio());
		System.out.println("  Numero de repeticoes: " + aTesteServico.getNumeroRepeticoes());

		Enumeration<Reagente> enumeracao = aTesteServico.getReagentes().elements();

		while (enumeracao.hasMoreElements()) {
			System.out.println("  Reagente: " + enumeracao.nextElement().getNome());
		}
	}

	// R21 - Escolher um servico num determinado estado

	public static Servico escolherServico(Scanner aScanner, Vector<Servico> aServicos, String aEstado) {

		Vector<Servico> disponiveis = new Vector<Servico>();

		Enumeration<Servico> enumeracao = aServicos.elements();

		while (enumeracao.hasMoreElements()) {

			Servico servico = enumeracao.nextElement();

			if (servico.getEstado().equals(aEstado)) {

				disponiveis.add(servico);
				mostrarServico(servico);
			}
		}

		if (disponiveis.isEmpty()) {
			System.out.println("Nao existem servicos disponiveis.");
			return null;
		}

		System.out.print("\nCodigo do servico: ");
		int codigo = aScanner.nextInt();
		aScanner.nextLine();

		Enumeration<Servico> pesquisa = disponiveis.elements();

		while (pesquisa.hasMoreElements()) {

			Servico servico = pesquisa.nextElement();

			if (servico.getCodigo() == codigo) {
				return servico;
			}
		}

		System.out.println("Codigo invalido.");

		return null;
	}

	// R10 e R17 - Aprovar ou rejeitar pedidos de servico

	public static void decidirPedidoServico(Scanner aScanner, GereServico aGestorServicos) {

		System.out.println("\n===== PEDIDOS DE SERVICO PENDENTES =====");

		Servico servico = escolherServico(aScanner, aGestorServicos.getServicos(), "SOLICITADO");

		if (servico == null) {
			return;
		}

		System.out.println("\n1 - Aprovar");
		System.out.println("2 - Rejeitar");

		System.out.print("Escolha uma opcao: ");
		int decisao = aScanner.nextInt();
		aScanner.nextLine();

		if (decisao == 1) {

			if (aGestorServicos.aprovarServico(servico)) {
				System.out.println("Servico aceite. Deve nomear um tecnico responsavel.");
			}

		} else if (decisao == 2) {

			if (aGestorServicos.rejeitarServico(servico)) {
				System.out.println("Servico anulado.");
			}

		} else {
			System.out.println("Decisao invalida.");
		}
	}

	// R18 - Nomear o tecnico responsavel

	public static void nomearTecnico(Scanner aScanner, GereUtilizador aGestor, GereServico aGestorServicos) {

		System.out.println("\n===== NOMEAR TECNICO =====");

		Vector<Tecnico> tecnicos = aGestor.getTecnicos();

		if (tecnicos.isEmpty()) {
			System.out.println("Nao existem tecnicos ativos.");
			return;
		}

		// Apenas servicos aceites que ainda nao tem tecnico
		Vector<Servico> semTecnico = new Vector<Servico>();

		Enumeration<Servico> enumeracao = aGestorServicos.getServicos().elements();

		while (enumeracao.hasMoreElements()) {

			Servico servico = enumeracao.nextElement();

			if (servico.getTecnico() == null) {
				semTecnico.add(servico);
			}
		}

		Servico servico = escolherServico(aScanner, semTecnico, "ACEITE");

		if (servico == null) {
			return;
		}

		System.out.println("\nTecnicos:");

		for (int i = 0; i < tecnicos.size(); i++) {
			System.out.println((i + 1) + " - " + tecnicos.elementAt(i).getNome());
		}

		System.out.print("Escolha o numero do tecnico: ");
		int numero = aScanner.nextInt();
		aScanner.nextLine();

		if (numero >= 1 && numero <= tecnicos.size()) {

			if (aGestorServicos.nomearTecnico(servico, tecnicos.elementAt(numero - 1))) {
				System.out.println("Tecnico nomeado com sucesso!");
			}

		} else {
			System.out.println("Numero de tecnico invalido.");
		}
	}

	// R14, R21 d) e R23 - O tecnico responsavel processa o servico

	public static void processarServico(Scanner aScanner, GereServico aGestorServicos, Tecnico aTecnico) {

		System.out.println("\n===== PROCESSAR SERVICO =====");

		if (aGestorServicos.getReagentes().isEmpty()) {
			System.out.println("Insira primeiro os reagentes quimicos.");
			return;
		}

		Servico servico = escolherServico(aScanner, aGestorServicos.getServicosTecnico(aTecnico), "ACEITE");

		if (servico == null) {
			return;
		}

		Enumeration<TesteServico> enumeracao = servico.getTestes().elements();

		while (enumeracao.hasMoreElements()) {
			registarDadosTeste(aScanner, aGestorServicos, enumeracao.nextElement());
		}

		if (aGestorServicos.tratarServico(servico)) {
			System.out.println("Servico tratado com sucesso!");
		}
	}

	// R23 - Analista, director, anticorpo, laboratorio, reagentes e repeticoes
	public static void registarDadosTeste(Scanner aScanner, GereServico aGestorServicos, TesteServico aTesteServico) {

		System.out.println("\nTeste: " + aTesteServico.getTeste().getDescricao());

		System.out.print("Analista de laboratorio: ");
		aTesteServico.setAnalista(aScanner.nextLine());

		System.out.print("Director: ");
		aTesteServico.setDirector(aScanner.nextLine());

		aTesteServico.setAnticorpo(escolherAnticorpo(aScanner));

		System.out.print("Laboratorio de certificacao: ");
		aTesteServico.setLaboratorio(aScanner.nextLine());

		escolherReagentes(aScanner, aGestorServicos.getReagentes(), aTesteServico);

		int repeticoes;

		do {

			System.out.print("Numero de repeticoes: ");
			repeticoes = aScanner.nextInt();
			aScanner.nextLine();

		} while (repeticoes < 1);

		aTesteServico.setNumeroRepeticoes(repeticoes);
	}

	// R23 - Tipo de anticorpo: IgA, IgG ou IgM
	public static String escolherAnticorpo(Scanner aScanner) {

		while (true) {

			System.out.println("Anticorpo: 1 - IgA | 2 - IgG | 3 - IgM");

			System.out.print("Escolha uma opcao: ");
			int opcao = aScanner.nextInt();
			aScanner.nextLine();

			switch (opcao) {

			case 1:
				return "IgA";

			case 2:
				return "IgG";

			case 3:
				return "IgM";

			default:
				System.out.println("Opcao invalida.");
			}
		}
	}

	// R23 - Reagentes quimicos usados no teste
	public static void escolherReagentes(Scanner aScanner, Vector<Reagente> aReagentes, TesteServico aTesteServico) {

		System.out.println("Reagentes quimicos:");

		for (int i = 0; i < aReagentes.size(); i++) {
			System.out.println((i + 1) + " - " + aReagentes.elementAt(i).getNome());
		}

		int numero;

		do {

			System.out.print("Numero do reagente usado (pelo menos um, 0 para terminar): ");
			numero = aScanner.nextInt();
			aScanner.nextLine();

			if (numero >= 1 && numero <= aReagentes.size()) {

				Reagente reagente = aReagentes.elementAt(numero - 1);

				if (!aTesteServico.getReagentes().contains(reagente)) {
					aTesteServico.adicionarReagente(reagente);
				}

			} else if (numero != 0) {
				System.out.println("Numero invalido.");
			}

		} while (numero != 0 || aTesteServico.getReagentes().isEmpty());
	}

	// R14, R19 e R21 e) - O tecnico finaliza o servico e indica o valor total

	public static void finalizarServico(Scanner aScanner, GereServico aGestorServicos, Tecnico aTecnico) {

		System.out.println("\n===== FINALIZAR SERVICO =====");

		Servico servico = escolherServico(aScanner, aGestorServicos.getServicosTecnico(aTecnico), "TRATADO");

		if (servico == null) {
			return;
		}

		System.out.print("Valor total: ");
		double valor = aScanner.nextDouble();
		aScanner.nextLine();

		if (aGestorServicos.finalizarServico(servico, valor)) {
			System.out.println("Servico finalizado com sucesso!");
		} else {
			System.out.println("Valor invalido.");
		}
	}
}
