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
	
	public Conta buscarConta(int número) {
		int índice = número - 102;
		if (índice >= 0 && índice < contas.size()) {
            return contas.get(índice);
        }
        System.out.println("Conta não encontrada!");
        return null;
	}
	
	public void realizarDeposito(int número, double valor) {
		Conta conta = buscarConta(número);
		if (conta != null) {
            conta.depositar(valor);
		}
		
	}
	
}
