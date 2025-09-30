package alfa_agropecuaria.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
	//Atributos da Classe
	private int numero;
	private int tipo;
	private String titular;
	
	public Conta(int numero, int tipo, String titular) {
		super();
		this.numero = numero;
		this.tipo = tipo;
		this.titular = titular;
	}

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
	
	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	
	/*
	public boolean sacar (float valor) {//Boolean porque o saque pode dar certo ou não (True ou False)
		if(this.saldo < valor) {
		System.out.println("\nSaldo Insuficiente!");	
		return false; //A operação não deu certo
		}
		
		this.saldo = this.saldo - valor;
		
		return true;
	}
	
	public void depositar (float valor) {
		this.saldo = this.saldo + valor;
	}
	*/
	public void visualizar() {
			
		String tipo = "";
		
		switch (this.tipo) {
		case 1 -> tipo = "Conta Cliente";
		case 2 -> tipo = "Conta Fornecedor";
		default -> tipo = "Desconhecido";
		}
		
		System.out.println("\n****************************");
		System.out.println("Dados da Conta");
		System.out.println("****************************");
		System.out.printf("Numero da conta: %d%n", this.numero);
		System.out.printf("Tipo da conta: %s%n", tipo); 
		System.out.printf("Titular da conta: %s%n", this.titular);
		}
		

}
