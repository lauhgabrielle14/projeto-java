package alfa_agropecuaria;

import java.util.InputMismatchException;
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

		/*
		 * //Instanciar objetos da Classe Conta //Primeiro criar a variável que será o
		 * tipo do nosso obejto //Conta é o tipo, c1 o nome e passamos os dados da minha
		 * conta (Aqueles que criamos como modelo dentro de Conta //O f é porque é float
		 * 
		 * Conta c1 = new Conta(1, 123, 1, "Lauren Fogaça", 500000.00f); //Vamos testar
		 * criar outra conta Conta c2 = new Conta(2, 123, 2, "Vitor Fogaça",
		 * 500000.00f);
		 * 
		 * //O que estamos fazendo é encapsulamento, protegendo os atributos para serem
		 * manupilados apenas com Get e Set //Testando se nossa criação de objeto deu
		 * certo //Usamos o Get para acessarmos o valor
		 * System.out.println("O saldo da conta eh: " + c1.getSaldo());
		 * 
		 * //Testando mudar o atributo com o método Set c1.setSaldo(600000.00f);
		 * 
		 * System.out.println("O saldo da conta eh: " + c1.getSaldo());
		 * 
		 * //Para visualizarmos todos os dados, teriamos que fazer 5 sysouts para ver, o
		 * que não é viável //Então vamos criar um método para visualizarmos tudo (Lá na
		 * Classe CONTA). c1.visualizar(); c2.visualizar();
		 * 
		 * System.out.println("\n");
		 * 
		 * System.out.println(c1.sacar(1000));
		 * System.out.println("O saldo da conta eh: " + c1.getSaldo());
		 * 
		 * System.out.println(c2.sacar(1000000));
		 * System.out.println("O saldo da conta eh: " + c2.getSaldo());
		 * 
		 * c1.depositar(5000); System.out.println("\nO saldo da conta eh: " +
		 * c1.getSaldo());
		 */

		/*
		 * CRIAMOS CONTA CORRENTE E CONTA POUPANÇA // Instanciar objetos da Classe
		 * ContaCorrente e testando essa nova classe que é // uma extensão de Conta
		 * 
		 * ContaCorrente cc1 = new ContaCorrente(3, 456, 1, "Nívea Fogaça", 1000000.00f,
		 * 100000.00f); cc1.visualizar();
		 * 
		 * System.out.println(cc1.sacar(2000000.00f)); cc1.visualizar();
		 * 
		 * System.out.println(cc1.sacar(2000.00f)); cc1.visualizar();
		 * 
		 * cc1.depositar(5000.00f); // Não usamos o print porque ele é método void
		 * (Vazio, não retorna valor! Ele // vai fazer e não vai te devolver nada.
		 * Diferente do método sacar que é um // boolean, ou retorna que deu certo ou
		 * que não deu) cc1.visualizar();
		 * 
		 * // Instanciar objetos da Classe ContaPoupanca e testando a nossa classe que é
		 * // outra extensão de Conta
		 * 
		 * ContaPoupanca cp1 = new ContaPoupanca(14, 253, 2, "Carmen Campos",
		 * 800000.00f, 20); cp1.visualizar();
		 * 
		 * System.out.println(cp1.sacar(1000000));
		 * System.out.println("O saldo da conta eh: " + cp1.getSaldo());
		 * 
		 * cp1.depositar(5000); System.out.println("\nO saldo da conta eh: " +
		 * cp1.getSaldo());
		 * 
		 * System.out.println(cp1.sacar(200.00f)); cp1.visualizar();
		 */
		//Criando conta 1 e 2 para testarmos
		//criarContasTeste();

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
			System.out.println("        6 - Buscar Conta por Titular                 ");
			System.out.println("        7 - Apagar Conta                             ");
			System.out.println("        8 - Inserir Produto na Lista de Compras      ");
			System.out.println("        9 - Inserir Produto no Catálogo              ");
			System.out.println("        10- Acessar Lista de Produtos no Catálogo    "); //ListarTODOSPRODUTOS
			System.out.println("        0 - Sair                                     ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     " + Cores.TEXT_CYAN);
			
			/*
			Conta
			Cliente
			Fornecedor
			
			cliente (inserir produtos na lista de compras)
			(Remover produto da lista de compras)
			(Procurar pelo nome do produto)
			
			cliente:
				numero da conta
				titular
				cpf
				lista de produtos
				total de compra
				
			fornecedor:
				numero da conta
				titular
				cnpj
				lista de produtos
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
				System.out.println(Cores.TEXT_WHITE + "Procurar pelo Títular da Conta\n\n");
				procurarPorTitular();
				keyPress();
				break;
			case 7:
				System.out.println(Cores.TEXT_WHITE + "Apagar a Conta\n\n");
				deletarConta();
				keyPress();
				break;
			case 8:
				System.out.println(Cores.TEXT_WHITE + "Inserir Produto na Lista de Compras\n\n");
				
				keyPress();
				break;
			case 9:
				System.out.println(Cores.TEXT_WHITE + "Inserir Produto no Catálogo\n\n");
				inserirNoCatalogo();
				keyPress();
				break;	
			case 10:
				System.out.println(Cores.TEXT_WHITE + "Acessar Lista de Produtos no Catálogo\n\n");
				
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

	// Criamos um método e dentro dele nós trouxemos o método cadastrar de
	// ContaController
	/*
	private static void criarContasTeste() {
		contaController.cadastrar(
				new ContaCorrente(contaController.gerarNumero(), 456, 1, "Nívea Fogaça", 1000000.00f, 100000.00f));
		contaController
				.cadastrar(new ContaPoupanca(contaController.gerarNumero(), 253, 2, "Carmen Campos", 800000.00f, 20));
	}

	// Apenas criamos um método para listarmos as contas usando o método listar de
	// ContaController
	private static void listarContas() {
		contaController.listarTodas();
	} */

	// Agora vamos adicionar o método para cadastro
	private static void cadastrarConta() {
		System.out.print("Digite o nome do Titular: ");
		//leia.skip("\\R");
		String titular = leia.nextLine();
		
		System.out.print("Digite o Tipo da conta (1 - CC | 2 - CF ): ");
		int tipo = leia.nextInt();

		switch (tipo) {
		case 1 -> {
			System.out.println("Formato CPF (11 Dígitos) : xxxxxxxxxxx");
			System.out.print("Digite o CPF: ");
			String cpf = leia.nextLine();
			leia.nextLine();
			contaController.cadastrarClientes(new ContaCliente(contaController.gerarNumero(), tipo, titular, cpf));
		}
		case 2 -> {
			System.out.println("Formato CNPJ (14 Dígitos) : xxxxxxxxxxxxxx");
			System.out.print("Digite o CNPJ: ");
			String cnpj = leia.nextLine();
			//leia.nextLine();
			
			contaController.cadastrarFornecedores(new ContaFornecedor(contaController.gerarNumero(), tipo, titular, cnpj));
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
				
				System.out.print("\nDeseja adicionar o item %s de preço unitário R$%.2f ao Catálogo? (S | N): ");
				String confirmacao = leia.nextLine();
				
				if (confirmacao.equalsIgnoreCase("S")) {
				contaController.inserirNoCatalogo(numero, produto , preco);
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
	/*	
	private static void sacar () {

		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		System.out.print("Digite o valor do saque: ");
		float valor = leia.nextFloat();
		leia.nextLine();
		
		contaController.sacar(numero, valor);
	}
	
	private static void depositar () {
		
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		System.out.print("Digite o valor do depósito: ");
		float valor = leia.nextFloat();
		leia.nextLine();
		
		contaController.depositar(numero, valor);
	}
	
	private static void transferir () {
		System.out.print("Digite o número da conta de origem: ");
		int numeroOrigem = leia.nextInt();
		leia.nextLine();
		
		System.out.print("Digite o número da conta de destino: ");
		int numeroDestino= leia.nextInt();
		leia.nextLine();
		
		System.out.print("Digite o valor da transferência: ");
		float valor = leia.nextFloat();
		leia.nextLine();
		
		contaController.transferir(numeroOrigem, numeroDestino, valor);
	}*/
	
	private static void procurarPorTitular () {
		System.out.print("Digite o nome do títular da conta: ");
		String titular = leia.nextLine();


		contaController.listarPorTitular(titular);
		
	}
}