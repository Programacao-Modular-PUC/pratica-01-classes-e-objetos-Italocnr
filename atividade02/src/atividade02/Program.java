package atividade02;

import java.util.Scanner;

public class Program {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String firstName;
		String lastName;
		int age;
		double height, weight;

		
		System.out.println("Digite o seu nome:");
		firstName = sc.nextLine();
		System.out.println("Digite seu sobrenome: ");
		lastName = sc.nextLine();
		System.out.println("Digite a sua idade:");
		age = sc.nextInt();
		System.out.println("Digite a sua altura: ");
		height = sc.nextDouble();
		System.out.println("Digite o seu peso: ");
		weight = sc.nextDouble();
		
		Pessoa pessoa = new Pessoa(firstName,lastName,age,height,weight);


		pessoa.calculateIMC();
	
		
		System.out.printf("Ola, %s %s, conforme os dados informados seu IMC e %.2f e sua "
				+ "faixa de massa corporal e %s", pessoa.getFirstName(), pessoa.getLastName(), pessoa.getIMC(), pessoa.calculateBodyMassRange());
	
		sc.close();
	}
}
