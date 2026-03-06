package model.entities;

public record Saldo(double valor) {
	public Saldo{
		if (valor < 0.0)
			throw new IllegalArgumentException("Saldo inicial inválido!");
	}
	@Override
	public String toString() {
		return String.format("%.2f", valor);
	}
}
