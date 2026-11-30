
package code;

import java.util.Scanner;
import java.util.Enumeration;
import java.util.Vector;

public class Principal {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		GereUtilizador gestor = new GereUtilizador();

		int opcao;

		do {

			// R7 - Criar o primeiro administrador
			if (!gestor.existemUtilizadores()) {
				criarAdministradorInicial(scanner, gestor);
			}

			opcao = mostrarMenuInicial(scanner);

			switch (opcao) {

			case 1:
				iniciarSessao(scanner, gestor);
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

	public static void iniciarSessao(Scanner aScanner, GereUtilizador aGestor) {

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
			menuAdministrador(aScanner, aGestor);
		} else {
			menuUtilizador(aScanner, utilizadorAutenticado);
		}

		// R9 - Despedida

		System.out.println("\nAdeus " + utilizadorAutenticado.getNome());
	}

	// Menu do administrador

	public static void menuAdministrador(Scanner aScanner, GereUtilizador aGestor) {

		int opcaoAdmin = 0;

		while (opcaoAdmin != 2) {

			System.out.println("\n===== MENU ADMINISTRADOR =====");
			System.out.println("1 - Gerir pedidos de registo");
			System.out.println("2 - Terminar sessao");

			System.out.print("Escolha uma opcao: ");
			opcaoAdmin = aScanner.nextInt();
			aScanner.nextLine();

			switch (opcaoAdmin) {

			case 1:
				gerirPedidosRegisto(aScanner, aGestor);
				break;

			case 2:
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

	// Menu dos restantes utilizadores

	public static void menuUtilizador(Scanner aScanner, Utilizador aUtilizador) {

		int opcaoUtilizador = 0;

		while (opcaoUtilizador != 2) {

			System.out.println("\n===== MENU UTILIZADOR =====");
			System.out.println("1 - Consultar os meus dados");
			System.out.println("2 - Terminar sessao");

			System.out.print("Escolha uma opcao: ");
			opcaoUtilizador = aScanner.nextInt();
			aScanner.nextLine();

			if (opcaoUtilizador == 1) {

				System.out.println("\nUsername: " + aUtilizador.getUsername());

				System.out.println("Nome: " + aUtilizador.getNome());

				System.out.println("Email: " + aUtilizador.getEmail());

			} else if (opcaoUtilizador != 2) {

				System.out.println("Opcao invalida.");
			}
		}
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
}
