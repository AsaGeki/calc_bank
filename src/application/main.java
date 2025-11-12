package application;

import java.util.Locale;
import java.util.Scanner;
import services.conta;

public class main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o número da sua conta: ");
			int codigo = sc.nextInt();
			sc.nextLine();
		System.out.print("\nDigite o nome do titular da conta: ");
			String nome = sc.nextLine();
			
		System.out.print("\nVocê vai fazer um depósito inicial? ");
			char resposta = sc.next().charAt(0);
		double dinheiro = 0.0;
			
		while (resposta != 's' && resposta != 'S' && resposta != 'n' && resposta != 'N') {
			System.out.println("Você não digitou uma resposta válida, por favor tente novamente.");
			System.out.print("Você vai fazer um depósito inicial?");
				resposta = sc.next().charAt(0);
		}
		
		if (resposta == 's' || resposta == 'S') {
			System.out.print("Digite o valor do depósito inicial: ");
				dinheiro = sc.nextDouble();
		}
	
		conta conta = new conta(codigo, nome, dinheiro);
		
		System.out.println("\nCONFIRMAÇÃO DA CONTA");
		System.out.printf("- Conta: %d\n"
				+ "- Dono: %s\n"
				+ "- Balanço: R$%.2f\n", codigo, nome, dinheiro);
		
		System.out.print("\nDeseja fazer um saque? ");
			resposta = sc.next().charAt(0);
		
		while (resposta != 's' && resposta != 'S' && resposta != 'n' && resposta != 'N') {
			System.out.println("Você não digitou uma resposta válida, por favor tente novamente.");
			System.out.print("Deseja fazer um saque? ");
				resposta = sc.next().charAt(0);
		}
		if (resposta == 's' || resposta == 'S') {
			System.out.print("Digite o valor do saque: ");
				double saque = sc.nextDouble();
			conta.saque(saque);
		}
		System.out.println("\nCONFIRMAÇÃO DA CONTA");
		System.out.printf("- Conta: %d\n"
				+ "- Dono: %s\n"
				+ "- Balanço: R$%.2f\n", codigo, conta.getNome(), conta.getDinheiro());
		
		System.out.print("\nDeseja fazer um depósito? ");
			resposta = sc.next().charAt(0);
	
		while (resposta != 's' && resposta != 'S' && resposta != 'n' && resposta != 'N') {
			System.out.println("Você não digitou uma resposta válida, por favor tente novamente.");
			System.out.print("Deseja fazer um depósito? ");
				resposta = sc.next().charAt(0);
		}
		if (resposta == 's' || resposta == 'S') {
			System.out.print("Digite o valor do depósito: ");
				double deposito = sc.nextDouble();
			conta.deposito(deposito);
		}
		System.out.println("\nCONFIRMAÇÃO DA CONTA");
		System.out.printf("- Conta: %d\n"
			+ "- Dono: %s\n"
			+ "- Balanço: R$%.2f\n", codigo, conta.getNome(), conta.getDinheiro());
		
			
		System.out.println("FIM.");
		sc.close();
	}

}
