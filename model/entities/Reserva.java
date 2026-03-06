package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reserva {
	private Integer numeroQuarto = null;
	private LocalDate checkin = null;
	private LocalDate checkout = null;
	
	LocalDate hoje = LocalDate.now();
	
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public Reserva() {}
	public Reserva(Integer numeroQuarto, LocalDate checkin, LocalDate checkout) throws Exception {
		this.numeroQuarto = numeroQuarto;
		setCheckin(checkin);
		setCheckout(checkout);
	
	}
	//////////////////////////////////////////////////////////////////////////////////////////////
	 
	public Integer getNumeroQuarto() {
		return numeroQuarto;
	}
	public void setNumeroQuarto(Integer numeroQuarto) {
		this.numeroQuarto = numeroQuarto;
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////
	
	public LocalDate getCheckin() {
		return checkin;
	}
	public void setCheckin(LocalDate checkin) throws Exception {
		if (checkin.isBefore(hoje)) {
			throw new Exception("Essa data já passou!");
		}
		this.checkin = checkin;
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////
	
	public LocalDate getCheckout() {
		return checkout;
	}
	public void setCheckout(LocalDate checkout) throws Exception {
		if (checkout.isBefore(checkin)) {
			throw new Exception("Dia do Check-In maior que o de Check-Out");
		}
		else if(checkout.isBefore(hoje)) {
			throw new Exception("Essa data já passou!");
		}
		this.checkout = checkout;
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////
	
	public Integer duracao() {
		Integer diaIn = checkin.getDayOfMonth();
		Integer diaOut = checkout.getDayOfMonth();
		
		return diaOut - diaIn;
	}
	
	public void atualizarData(LocalDate checkin, LocalDate checkout) throws Exception{
		if (checkout.isBefore(checkin)) {
			throw new Exception("Dia do Check-In maior que o de Check-Out");
		}
		this.checkin = checkin;
		this.checkout = checkout;
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Reserva: Sala " + numeroQuarto);
		sb.append(", check-in: " + checkin.format(formato));
		sb.append(", check-out: " + checkout.format(formato));
		sb.append(", " + duracao() + " noites");
		
		return sb.toString();
	}
}	