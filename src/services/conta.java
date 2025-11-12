package services;

public class conta {
	private int codigo;
	private String nome;
	private double dinheiro;
	
	public conta(int codigo, String nome, double dinheiro) {
		this.codigo = codigo;
		this.nome = nome.trim();
		this.dinheiro = dinheiro;
	}
	
	public int getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getDinheiro() {
		return dinheiro;
	}
	
	public void deposito(double deposito) {
		this.dinheiro = dinheiro + deposito;
	}
	
	public void saque(double saque) {
		this.dinheiro = dinheiro - saque - 5;
	}
	
}
