package alfa_agropecuaria.model;

import java.util.ArrayList;
import java.util.List;

public class ContaFornecedor extends Conta {
	private String cnpj; 
	// Formato comum: xx.xxx.xxx/xxxx-xx
	List<String> catalogo = new ArrayList<>();
	List<Float> precos = new ArrayList<>();
	
	
		
	public ContaFornecedor(int numero, int tipo, String titular, String cnpj) {
		super(numero, tipo, titular);
		this.cnpj = cnpj;
		this.catalogo = new ArrayList<>();
		this.precos = new ArrayList<>();
	}

		
	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}



	public List<Float> getPrecos() {
		return precos;
	}

	public void setPrecos(List<Float> precos) {
		this.precos = precos;
	}


	public List<String> getCatalogo() {
		return catalogo;
	}

	public void setCatalogo(List<String> catalogo) {
		this.catalogo = catalogo;
	}


/*
	@Override
	public boolean sacar (float valor) {
		if(this.getSaldo() + this.getLimite() < valor) {
		System.out.println("\nSaldo Insuficiente!");	
		return false;
		}
		
		this.setSaldo(this.getSaldo() - valor);
		
		return true;
	}
	*/
	
	
	@Override
	public void visualizar () {
		super.visualizar();
		System.out.printf("CNPJ do Fornecedor: R$ %s%n", this.cnpj);
		System.out.printf("Catálogo do Fornecedor: R$ %s%n", this.catalogo);
	}
}
