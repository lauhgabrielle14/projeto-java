package alfa_agropecuaria;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import alfa_agropecuaria.controller.ContaController;
import alfa_agropecuaria.model.Conta;
import alfa_agropecuaria.model.ContaCliente;
import alfa_agropecuaria.model.ContaFornecedor;
import alfa_agropecuaria.util.Cores;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	// Colocamos ele aqui fora para ele se tornar global e
	// poder ser usado em qualquer método e definimos ele
	// como private static final (Final significa que ele
	// não será modificado, assim como quando criamos
	// constante)
	private static final ContaController contaController = new ContaController();

	// Instanciamos um objeto do tipo conta controller e a partir disso temos
	// acessos a todos os métodos que existem em ContaController
	public static void main(String[] args) {

		int opcao;
		criarContasTeste();

		while (true) {

			System.out.println(Cores.TEXT_PURPLE + Cores.ANSI_BLACK_BACKGROUND
					+ "*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                  ALFA AGROPECUÁRIA                  ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("        1 - Criar Conta                              ");
			System.out.println("        2 - Listar todas as Contas Existentes        ");
			System.out.println("        3 - Listar todas as Contas Cliente           ");
			System.out.println("        4 - Listar todas as Contas Fornecedores      ");
			System.out.println("        5 - Buscar Conta por Numero                  ");
			System.out.println("        6 - Apagar Conta                             ");
			System.out.println("        7 - Inserir Produto na Lista de Compras      ");
			System.out.println("        8 - Inserir Produto no Catálogo              ");
			System.out.println("        9 - Acessar Lista de Produtos no Catálogo    "); // ListarTODOSPRODUTOS
			System.out.println("        0 - Sair                                     ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     " + Cores.TEXT_CYAN);

			/*
			 * Conta Cliente Fornecedor
			 * 
			 * cliente (inserir produtos na lista de compras) (Remover produto da lista de
			 * compras) (Procurar pelo nome do produto)
			 * 
			 * cliente: numero da conta titular cpf lista de produtos total de compra
			 * 
			 * fornecedor: numero da conta titular cnpj lista de produtos
			 */

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 8");
				// Se escrever uma letra ele vai detectar e
				// ao invés de aparecer aqueles erros
				// malucos, ele mostra o que doi
				// (Tratamento de erro)
				leia.nextLine();
			}
			if (opcao == 0) {
				System.out.println(Cores.TEXT_PURPLE + "\nBanco da Sapi - O seu Futuro começa aqui!");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_WHITE + "Criar Conta\n\n");
				cadastrarConta();
				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_WHITE + "Listar todas as Contas\n\n");
				listarContas();
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_WHITE + "Listar todas as Contas dos Clientes\n\n");
				listarContasClientes();
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_WHITE + "Listar todas as Contas dos Fornecedores\n\n");
				listarContasFornecedores();

				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_WHITE + "Procurar pelo Número da Conta\n\n");
				procurarContaPorNumero();
				keyPress();
				break;
			case 6:
				System.out.println(Cores.TEXT_WHITE + "Apagar a Conta\n\n");
				deletarConta();
				keyPress();
				break;
			case 7:
				System.out.println(Cores.TEXT_WHITE + "Inserir Produto na Lista de Compras\n\n");
				inserirNaListaDeCompras();
				keyPress();
				break;
			case 8:
				System.out.println(Cores.TEXT_WHITE + "Inserir Produto no Catálogo\n\n");
				inserirNoCatalogo();
				keyPress();
				break;
			case 9:
				System.out.println(Cores.TEXT_WHITE + "Acessar Lista de Produtos no Catálogo\n\n");
				contaController.listarTodosProdutos();
				keyPress();
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				break;
			}
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Lauren Gabrielle Fogaça");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("https://github.com/lauhgabrielle14");
		System.out.println("*********************************************************");
	}

	// Criamos esse método para ele parar de exibir o menu sem deixar o usuário ler,
	// nele só continua quando o usuário der um Enter
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\nPressione Enter para continuar...");
		leia.nextLine();
	}

	private static void criarContasTeste() {
		contaController.cadastrarClientes(new ContaCliente(contaController.gerarNumero(), 1, "Lauren", "87653647829"));
		contaController
				.cadastrarFornecedores(new ContaFornecedor(contaController.gerarNumero(), 2, "Juddy", "422583652367"));
	}

	private static void cadastrarConta() {
		System.out.print("Digite o nome do Titular: ");
		// leia.skip("\\R");
		String titular = leia.nextLine();

		System.out.print("Digite o Tipo da conta (1 - CC | 2 - CF ): ");
		int tipo = leia.nextInt();

		switch (tipo) {
		case 1 -> {
			System.out.println("Formato CPF (11 Dígitos) : xxxxxxxxxxx");
			System.out.print("Digite o CPF: ");
			leia.nextLine();
			String cpf = leia.nextLine();

			contaController.cadastrarClientes(new ContaCliente(contaController.gerarNumero(), tipo, titular, cpf));
		}
		case 2 -> {
			System.out.println("Formato CNPJ (14 Dígitos) : xxxxxxxxxxxxxx");
			System.out.print("Digite o CNPJ: ");
			leia.nextLine();
			String cnpj = leia.nextLine();

			contaController
					.cadastrarFornecedores(new ContaFornecedor(contaController.gerarNumero(), tipo, titular, cnpj));
		}
		default -> System.out.println(Cores.TEXT_RED + "Tipo de conta inválido!" + Cores.TEXT_RESET);
		}
	}

	private static void listarContas() {
		contaController.listarTodas();
	}

	private static void listarContasClientes() {
		contaController.listarTodosClientes();
	}

	private static void listarContasFornecedores() {
		contaController.listarTodosFornecedores();
	}

	private static void procurarContaPorNumero() {

		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();

		contaController.procutarPorNumero(numero);
	}

	private static void deletarConta() {

		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();

		Conta conta = contaController.buscarNaCollection(numero);

		if (conta != null) {

			System.out.print("\nTem certeza quue deseja excluir esta conta? (S/N): ");
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S")) {
				contaController.deletar(numero);
			} else {
				System.out.println("\nOperação cancelada!");
			}

		} else {
			System.out.printf("\nA conta número %d não foi encontrada!%n", numero);
		}

	}

	private static void inserirNoCatalogo() {
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		String produto;
		float preco;
		leia.nextLine();

		Conta conta = contaController.buscarNaCollection(numero);

		if (conta != null) {
			if (conta.getTipo() == 2) {
				System.out.print("\nDigite o produto a ser adicionado ao Catálogo: ");
				produto = leia.nextLine();
				System.out.print("\nDigite o preço unitário deste item: ");
				preco = leia.nextFloat();

				System.out.printf("\nDeseja adicionar o item %s de preço unitário R$%.2f ao Catálogo? (S | N): ",
						produto, preco);
				leia.nextLine();
				String confirmacao = leia.nextLine();

				if (confirmacao.equalsIgnoreCase("S")) {
					contaController.inserirNoCatalogo(numero, produto, preco);
				} else {
					System.out.println("\nOperação cancelada!");
				}

			} else {
				System.out.print("\nClientes não possuem autorização para inserir Produtos no Catálogo!\n");
			}

		} else {
			System.out.printf("\nA conta número %d não foi encontrada!%n", numero);
		}

	}

	private static void inserirNaListaDeCompras() {
		System.out.print("Digite o número da sua conta (Cliente): ");
		int numero = leia.nextInt();
		leia.nextLine();

		Conta conta = contaController.buscarNaCollection(numero);

		if (conta != null) {
			if (conta.getTipo() == 1) { // Verifica se é cliente

				// Primeiro, mostra todos os produtos disponíveis
				contaController.listarTodosProdutos();

				System.out.print("\nDigite o número da conta do Fornecedor: ");
				int numeroFornecedor = leia.nextInt();
				leia.nextLine();

				Conta contaFornecedor = contaController.buscarNaCollection(numeroFornecedor);

				if (contaFornecedor != null && contaFornecedor.getTipo() == 2) {
					ContaFornecedor fornecedor = (ContaFornecedor) contaFornecedor;

					// Mostra os produtos desse fornecedor específico
					System.out.println("\n----------------------------------------");
					System.out.printf("Produtos do fornecedor: %s%n", fornecedor.getTitular());
					System.out.println("----------------------------------------");

					List<String> catalogo = fornecedor.getCatalogo();
					List<Float> precos = fornecedor.getPrecos();

					if (catalogo.isEmpty()) {
						System.out.println("Este fornecedor não possui produtos no catálogo.");
						return;
					}

					for (int i = 0; i < catalogo.size(); i++) {
						System.out.printf("%d. %s - R$ %.2f%n", (i + 1), catalogo.get(i), precos.get(i));
					}

					System.out.print("\nDigite o número do produto que deseja adicionar: ");
					int indiceProduto = leia.nextInt() - 1; // -1 porque o índice começa em 0
					leia.nextLine();

					if (indiceProduto >= 0 && indiceProduto < catalogo.size()) {
						String produto = catalogo.get(indiceProduto);
						float preco = precos.get(indiceProduto);

						System.out.printf("\nDeseja adicionar '%s' (R$ %.2f) à sua lista de compras? (S | N): ",
								produto, preco);
						String confirmacao = leia.nextLine();

						if (confirmacao.equalsIgnoreCase("S")) {
							contaController.inserirNaListaDeCompras(numero, produto, preco);
						} else {
							System.out.println("\nOperação cancelada!");
						}
					} else {
						System.out.println("\n✗ Número de produto inválido!");
					}

				} else {
					System.out.println("\n✗ Fornecedor não encontrado!");
				}

			} else {
				System.out.println("\nFornecedores não podem adicionar produtos na lista de compras!");
			}
		} else {
			System.out.printf("\nA conta número %d não foi encontrada!%n", numero);
		}
	}

}