package lab2;

public class ContaPoupança extends Conta{

	public ContaPoupança(String cliente) {
		super(cliente);
	}

	@Override
	public double sacar(double valor) {
		if(saldo >= valor) {
			saldo -= valor;
		} else {
			System.out.println("Saldo insuficiente para o saque!");
		}
		return 0;
	}

	@Override
	public void trasferir(Conta destino, double valor) {
		if(saldo >= valor) {
			saldo -= valor;
			destino.depositar(valor);
		} else {
			System.out.println("Saldo insuficiente para a transferência!");
		}
		
	}

}
