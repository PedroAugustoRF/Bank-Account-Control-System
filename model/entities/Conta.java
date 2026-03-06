package model.entities;

public class Conta {
	private Integer numero;
	private String titular;
	private Saldo saldo;
	private LimiteSaque limiteSaque;
	
	public Conta(Integer numero, String titular, Saldo saldo, LimiteSaque limiteSaque) {
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldo;
		this.limiteSaque = limiteSaque;
	}
	
	public Integer getNumero() {
		return numero;
	}
	
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	
	public Saldo getSaldo() {
		return saldo;
	}
	
	public LimiteSaque getLimiteSaque() {
		return limiteSaque;
	}
	public void setLimiteSaque(LimiteSaque limiteSaque) {
		this.limiteSaque = limiteSaque;
	}
	
	public void deposito(Double valor) {
		if(valor <= 0.0)
			throw new IllegalArgumentException("Depósito inválido!");
		this.saldo = new Saldo(this.saldo.valor() + valor);
	}
	
	public void saque(Double valor) {
		if(valor > limiteSaque.limite()) {
			throw new IllegalArgumentException("Limite de saque menor que o valor inserido!");
		}
		else if(saldo.valor() < valor)
			throw new IllegalArgumentException("Saldo menor que o valor inserido!");
		
		this.saldo = new Saldo(this.saldo.valor() - valor);
	}
	
	@Override
	public String toString() {
		return String.format("%.2f", saldo);
	}
}