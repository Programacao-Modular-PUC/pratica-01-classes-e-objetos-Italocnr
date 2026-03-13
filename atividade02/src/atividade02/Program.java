package atividade02;

import java.util.Scanner;

public class Program {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Data date = new Data();
		
		String firstName;
		String lastName, birthday, dia, mes, ano;
		double height, weight;

		
		System.out.println("Digite o seu nome:");
		firstName = sc.nextLine();
		System.out.println("Digite seu sobrenome: ");
		lastName = sc.nextLine();
		System.out.println("Digite sua data de nascimento:");
		birthday = sc.nextLine();
		System.out.println("Digite a sua altura: ");
		height = sc.nextDouble();
		System.out.println("Digite o seu peso: ");
		weight = sc.nextDouble();
		
		dia = birthday.substring(0,2);
		mes = birthday.substring(3,5);
		ano = birthday.substring(6, 10);
		
		date.setDia(Integer.parseInt(dia));
		date.setMes(Integer.parseInt(mes));
		date.setAno(Integer.parseInt(ano));
		
		
		Pessoa pessoas = new Pessoa(firstName, lastName, height, weight);
		
		System.out.printf("%d", pessoas.getAge());
		
		sc.close();
	}
}
