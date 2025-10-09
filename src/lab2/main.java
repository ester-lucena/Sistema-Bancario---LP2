package lab2;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("==========================================");
		System.out.println("       Seja bem vindo ao MyBank");
		System.out.println("==========================================");
		
		Scanner leitor = new Scanner(System.in);
		int n = 0;
		do {
			System.out.println("\n Menu Principal: \n"
					+ "1. Criar Conta. \n"
					+ "2. Realizar Depósito. \n"
					+ "3. Realizar Saque. \n"
					+ "4. Realizar Transferencia. \n"
					+ "5. Listar Contas. \n"
					+ "6. Calcular Total de Tributos. \n"
					+ "7. Sair.");
			System.out.println("--------------------------------------------------------------");
			System.out.println("  Qual ação deseja realizar (digite o número respectivo): ");
			System.out.println("--------------------------------------------------------------");
			n = leitor.nextInt();
			
			Array_List banco = new Array_List();
			
			switch(n){
			case 1:
				System.out.println("Digite o nome do cliente: ");
				String cliente = leitor.nextLine();
				
				System.out.println("Digite o tipo da conta:"
						+ "1 - Conta Corrente "
						+ "2 - Conta Poupança");
				int tipo = leitor.nextInt();
				
				banco.criarConta(cliente, tipo);
				
				break;
				
			case 2:
				System.out.println("Digite o número da conta:");
				int número = leitor.nextInt();
				
				System.out.println("Digite o valor do depósito:");
				double valor = leitor.nextDouble();
				
				banco.realizarDeposito(número, valor);
				
				break;
				
			case 3:
				
				break;
				
			case 4:
				
				break;
				
			case 5:
				
				break;
				
			case 6:
				
				break;
				
			case 7:
				
				break;
				
			default:
					System.out.println("Número inválido. Digite um número que contenha uma ação!");
			}
		} while(n != 7);
	}
	
}
