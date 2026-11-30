
package code;

import java.util.Scanner;
import java.util.Enumeration;
import java.util.Vector;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GereUtilizador gestor = new GereUtilizador();

        // R7 - Criar o primeiro administrador

        if (!gestor.existemUtilizadores()) {

            System.out.println("Nao existem utilizadores registados.");
            System.out.println("Criar primeiro administrador:");

            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            Administrador administrador = new Administrador(
                username, password, nome, true, email, "ADMINISTRADOR"
            );

            if (gestor.criarAdministradorInicial(administrador)) {
                System.out.println("Administrador criado com sucesso!");
            }
        }

        // Menu inicial

        int opcaoInicial = 0;

        while (opcaoInicial != 3) {

            System.out.println("\n===== MENU INICIAL =====");
            System.out.println("1 - Iniciar sessao");
            System.out.println("2 - Fazer pedido de registo");
            System.out.println("3 - Sair");

            System.out.print("Escolha uma opcao: ");
            opcaoInicial = scanner.nextInt();
            scanner.nextLine();

            switch (opcaoInicial) {

                case 1:

                    // R1 - Autenticacao

                    System.out.println("\n===== LOGIN =====");

                    Utilizador utilizadorAutenticado = null;

                    while (utilizadorAutenticado == null) {

                        System.out.print("Username: ");
                        String usernameLogin = scanner.nextLine();

                        System.out.print("Password: ");
                        String passwordLogin = scanner.nextLine();

                        utilizadorAutenticado = gestor.autenticar(
                            usernameLogin, passwordLogin
                        );

                        if (utilizadorAutenticado == null) {
                            System.out.println(
                                "Dados incorretos ou utilizador inativo."
                            );
                        }
                    }

                    // R8 - Boas-vindas

                    System.out.println(
                        "\nBem-vindo " + utilizadorAutenticado.getNome()
                    );

                    // Menu do administrador

                    if (utilizadorAutenticado instanceof Administrador) {

                        int opcaoAdmin = 0;

                        while (opcaoAdmin != 2) {

                            System.out.println("\n===== MENU ADMINISTRADOR =====");
                            System.out.println("1 - Gerir pedidos de registo");
                            System.out.println("2 - Terminar sessao");

                            System.out.print("Escolha uma opcao: ");
                            opcaoAdmin = scanner.nextInt();
                            scanner.nextLine();

                            switch (opcaoAdmin) {

                                case 1:

                                    System.out.println(
                                        "\n===== PEDIDOS DE REGISTO PENDENTES ====="
                                    );

                                    Vector<PedidoRegisto> pedidosPendentes =
                                        new Vector<PedidoRegisto>();

                                    Enumeration<PedidoRegisto> enumeracao =
                                        gestor.getPedidosRegisto().elements();

                                    int contador = 1;

                                    while (enumeracao.hasMoreElements()) {

                                        PedidoRegisto pedido = enumeracao.nextElement();

                                        if (!pedido.getTratado()) {

                                            pedidosPendentes.add(pedido);

                                            System.out.println("\nPedido " + contador);
                                            System.out.println("Username: " +
                                                pedido.getUtilizador().getUsername());
                                            System.out.println("Nome: " +
                                                pedido.getUtilizador().getNome());
                                            System.out.println("Email: " +
                                                pedido.getUtilizador().getEmail());

                                            contador++;
                                        }
                                    }

                                    if (pedidosPendentes.isEmpty()) {

                                        System.out.println(
                                            "Nao existem pedidos pendentes."
                                        );

                                    } else {

                                        System.out.print(
                                            "\nEscolha o numero do pedido: "
                                        );

                                        int numeroPedido = scanner.nextInt();
                                        scanner.nextLine();

                                        if (numeroPedido >= 1 &&
                                            numeroPedido <= pedidosPendentes.size()) {

                                            PedidoRegisto pedidoEscolhido =
                                                pedidosPendentes.elementAt(
                                                    numeroPedido - 1
                                                );

                                            System.out.println("\n1 - Aprovar");
                                            System.out.println("2 - Rejeitar");

                                            System.out.print("Escolha uma opcao: ");
                                            int decisao = scanner.nextInt();
                                            scanner.nextLine();

                                            if (decisao == 1) {

                                                if (gestor.aprovarPedidoRegisto(
                                                    pedidoEscolhido)) {

                                                    System.out.println(
                                                        "Pedido aprovado com sucesso!"
                                                    );

                                                } else {

                                                    System.out.println(
                                                        "Nao foi possivel aprovar o pedido. " +
                                                        "Verifique se os dados ja existem."
                                                    );
                                                }

                                            } else if (decisao == 2) {

                                                if (gestor.rejeitarPedidoRegisto(
                                                    pedidoEscolhido)) {

                                                    System.out.println(
                                                        "Pedido rejeitado com sucesso!"
                                                    );

                                                } else {

                                                    System.out.println(
                                                        "Nao foi possivel rejeitar o pedido."
                                                    );
                                                }

                                            } else {

                                                System.out.println("Decisao invalida.");
                                            }

                                        } else {

                                            System.out.println("Numero de pedido invalido.");
                                        }
                                    }

                                    break;

                                case 2:
                                    System.out.println("A terminar sessao...");
                                    break;

                                default:
                                    System.out.println("Opcao invalida.");
                            }
                        }

                    } else {

                        // Menu dos restantes utilizadores

                        int opcaoUtilizador = 0;

                        while (opcaoUtilizador != 2) {

                            System.out.println("\n===== MENU UTILIZADOR =====");
                            System.out.println("1 - Consultar os meus dados");
                            System.out.println("2 - Terminar sessao");

                            System.out.print("Escolha uma opcao: ");
                            opcaoUtilizador = scanner.nextInt();
                            scanner.nextLine();

                            if (opcaoUtilizador == 1) {

                                System.out.println("\nUsername: " +
                                    utilizadorAutenticado.getUsername());

                                System.out.println("Nome: " +
                                    utilizadorAutenticado.getNome());

                                System.out.println("Email: " +
                                    utilizadorAutenticado.getEmail());

                            } else if (opcaoUtilizador != 2) {

                                System.out.println("Opcao invalida.");
                            }
                        }
                    }

                    // R9 - Despedida

                    System.out.println(
                        "\nAdeus " + utilizadorAutenticado.getNome()
                    );

                    break;

                case 2:

                    // R1 e R10 - Pedido de registo

                    System.out.println("\n===== NOVO REGISTO =====");

                    System.out.print("Username: ");
                    String novoUsername = scanner.nextLine();

                    System.out.print("Password: ");
                    String novaPassword = scanner.nextLine();

                    System.out.print("Nome: ");
                    String novoNome = scanner.nextLine();

                    System.out.print("Email: ");
                    String novoEmail = scanner.nextLine();

                    System.out.print("NIF: ");
                    String novoNif = scanner.nextLine();

                    System.out.print("Morada: ");
                    String novaMorada = scanner.nextLine();

                    System.out.print("Contacto telefonico: ");
                    String novoContacto = scanner.nextLine();

                    System.out.println("\nTipo de utilizador:");
                    System.out.println("1 - Utente");
                    System.out.println("2 - Tecnico");

                    System.out.print("Escolha uma opcao: ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    UtenteTecnico novoUtilizador = null;

                    if (tipo == 1) {

                        novoUtilizador = new Utente(
                            novoUsername, novaPassword, novoNome,
                            true, novoEmail, "UTENTE",
                            novoNif, novaMorada, novoContacto
                        );

                    } else if (tipo == 2) {

                        novoUtilizador = new Tecnico(
                            novoUsername, novaPassword, novoNome,
                            true, novoEmail, "TECNICO",
                            novoNif, novaMorada, novoContacto
                        );
                    }

                    if (novoUtilizador != null) {

                        PedidoRegisto pedido = new PedidoRegisto(novoUtilizador);

                        gestor.adicionarPedidoRegisto(pedido);

                        System.out.println(
                            "Pedido enviado para aprovacao do administrador."
                        );

                    } else {

                        System.out.println("Tipo de utilizador invalido.");
                    }

                    break;

                case 3:
                    System.out.println("A encerrar a aplicacao...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        }

        scanner.close();
    }
}
