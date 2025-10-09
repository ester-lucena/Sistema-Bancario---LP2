package lab2;

public abstract class Conta {
	protected String cliente;
	protected double saldo;
	protected static int número_conta = 101;
	
	public Conta(String cliente) {
		this.cliente = cliente;
		saldo = 0.0;
		número_conta++;
	}
	
	public String getCliente() {
		return cliente;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void depositar(double valor) {
		saldo += valor;
	}
	
	public abstract double sacar(double valor);
	public abstract void trasferir(Conta destino, double valor);
	
}
