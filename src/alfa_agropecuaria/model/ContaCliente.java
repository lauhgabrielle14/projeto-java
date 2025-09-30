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

	
	
	@Override 
	public void visualizar () {
		super.visualizar();
		System.out.printf("CPF da Conta: %S %n", this.cpf);
		System.out.printf("Lista de Compra Atual: %s%n", this.listaDeCompras);
		System.out.printf("Total à pagar: R$ %.2f%n", this.totalDaCompra);
	}

}
