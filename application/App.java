package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Conta;
import model.entities.LimiteSaque;
import model.entities.Saldo;

public class App {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Conta conta = null;
		
		System.out.println("Entre com as informações da conta: ");
		
		System.out.print("Número: ");
		Integer numero = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Titular: ");
		String titular = sc.nextLine();
		
		try {
			System.out.print("Saldo inicial: ");
			Double valor = sc.nextDouble();
			sc.nextLine();
			
			Saldo saldo = new Saldo(valor);
			
			System.out.print("Limite de Saque: ");
			Double limite = sc.nextDouble();
			sc.nextLine();
			
			LimiteSaque limiteSaque = new LimiteSaque(limite);
			
			conta = new Conta(numero, titular, saldo, limiteSaque);
			
		} catch(IllegalArgumentException e) {
			System.err.println(e.getMessage());
		}
		
		try {
			System.out.print("\nEntre com um valor para saque: ");
			Double valor = sc.nextDouble();
			sc.nextLine();
			conta.saque(valor);
			
		} catch(IllegalArgumentException e) {
			System.err.println(e.getMessage());
		}
		
		sc.close();
	}
}
