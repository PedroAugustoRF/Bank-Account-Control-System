package model.entities;

public record LimiteSaque(Double limite) {
	public LimiteSaque {
		if (limite< 0.0)
			throw new IllegalArgumentException("Saldo inicial inválido!");
	}
	@Override
	public String toString() {
		return String.format("%.2f", limite);
	}
}
