package alfa_agropecuaria.model;

import java.util.ArrayList;
import java.util.List;

public class ContaCliente extends Conta {
	
	private String cpf;
	// Formato comum: xxx.xxx.xxx-xx	
	List<String> listaDeCompras = new ArrayList<>();
	private float totalDaCompra;
	
	
	public ContaCliente(int numero, int tipo, String titular, String cpf) {
		super(numero, tipo, titular);
		this.cpf = cpf;
		this.listaDeCompras = new ArrayList<>();
		this.totalDaCompra = 0.0f;
	}
	
	

	public String getCpf() {
		return cpf;
	}



	public void setCpf(String cpf) {
		this.cpf = cpf;
	}



	public List<String> getListaDeCompras() {
		return listaDeCompras;
	}



	public void setListaDeCompras(List<String> listaDeCompras) {
		this.listaDeCompras = listaDeCompras;
	}



	public float getTotalDaCompra() {
		return totalDaCompra;
	}



	public void setTotalDaCompra(float totalDaCompra) {
		this.totalDaCompra = totalDaCompra;
	}

	/*
	@Override
	//Copiamos a estrutura do método sacar e mudamos as variaveis "this." para "this.get ou this.set" porque a classe ContaCorrente não possuí estes atributos, estamos extendendo
	public boolean sacar (float valor) {//Boolean porque o saque pode dar certo ou não (True ou False)
		if(this.getSaldo() + this.getLimite() < valor) {
		System.out.println("\nSaldo Insuficiente!");	
		return false; //A operação não deu certo
		}
		
		this.setSaldo(this.getSaldo() - valor);//Aqui usamos set para alterar o saldo
		
		return true;
	}
	*/
	
	
	@Override 
	public void visualizar () {
		super.visualizar();
		System.out.printf("CPF da Conta: %S %n", this.cpf);
		System.out.printf("Lista de Compra Atual: %s%n", this.listaDeCompras);
		System.out.printf("Total à pagar: R$ %.2f%n", this.totalDaCompra);
	}

}
