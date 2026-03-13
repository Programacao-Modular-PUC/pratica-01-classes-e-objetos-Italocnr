package atividade02;

import java.util.Scanner;

public class Program {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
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
		
		
		Data date = new Data(Integer.parseInt(dia), Integer.parseInt(mes), Integer.parseInt(ano));
		
		Pessoa pessoas = new Pessoa(firstName, lastName, height, weight);
		pessoas.setDataNascimento(date);
		pessoas.calculaIdade();
		System.out.printf("idade: %d", pessoas.getAge());

		
		sc.close();
	}
}
