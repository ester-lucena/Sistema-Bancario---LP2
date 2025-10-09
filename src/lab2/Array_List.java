package lab2;

import java.util.ArrayList;

public class Array_List {
	private ArrayList<Conta> contas = new ArrayList<>();
	
	public Conta criarConta(String cliente, int tipo) {
		Conta conta = null;
		if(tipo == 1) {
			conta = new ContaCorrente(cliente);
		} else if(tipo == 2) {
			conta = new ContaPoupança(cliente);
		} else {
			System.out.println("Tipo de conta inválida!");
		}
		
		contas.add(conta);
		return conta;
	}
	
}
