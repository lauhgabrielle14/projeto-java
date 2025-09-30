package alfa_agropecuaria.repository;

import alfa_agropecuaria.model.Conta;

public interface ContaRepository {
	//Métodos 
	public void listarTodas ();
	public void listarTodosClientes ();
	public void listarTodosFornecedores ();
	public void cadastrarClientes (Conta conta);
	public void cadastrarFornecedores (Conta conta);
	public void atualizar (Conta conta);
	public void procutarPorNumero (int numero);
	public void deletar (int numero);
	public void listarPorTitular (String titular); 
	public void inserirNaListaDeCompras(int numero, int tipo);
	public void inserirNoCatalogo(int numero, int tipo);
	public void listarTodosProdutos();

}
