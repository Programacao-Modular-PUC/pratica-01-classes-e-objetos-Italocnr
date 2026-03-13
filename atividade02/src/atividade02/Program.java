package atividade02;

import java.util.Scanner;

public class Program {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Pessoa pessoas[] = new Pessoa[10]; 
		
		String firstName,lastName, previousName = "", completeName = "";
		String  birthday, day, month, year;
		double height, weight;
		int cont=0;

		System.out.println("\t\t\t\tCADASTRO DE USUARIOS\t\t\t\t");
		for(int i=0; i < 10; i++) {
			System.out.printf("%dº Cadastro \n", i+1);
			System.out.println("Digite o seu nome:");
			firstName = sc.nextLine();
			System.out.println("Digite o sobrenome: ");
			lastName = sc.nextLine();
			completeName = firstName + lastName;
			if (completeName.equalsIgnoreCase(previousName)) {
				break;
			}
			previousName = completeName;
			System.out.println("Digite a data de nascimento:");
			birthday = sc.nextLine();
			System.out.println("Digite a altura: ");
			height = sc.nextDouble();
			System.out.println("Digite o peso: ");
			weight = sc.nextDouble();
			System.out.println("---------------------------------------------");
			
			day = birthday.substring(0,2);
			month = birthday.substring(3,5);
			year = birthday.substring(6, 10);
			
			Data date = new Data(Integer.parseInt(day), Integer.parseInt(month), Integer.parseInt(year));
			pessoas[i] = new Pessoa(firstName, lastName, height, weight);
			pessoas[i].setDateOfBirth(date);
			pessoas[i].calculateAge();
			pessoas[i].calculateIMC();
			
			cont++;
			sc.nextLine();
		}
		
		System.out.println("\n\t\t\tEXIBICAO DE CADASTROS\t\t\t");
		for(int i=0; i < cont; i++) {
			System.out.printf("Cadastro %d:\n", i+1);
			System.out.println("Nome completo: " + pessoas[i].getFirstName() + " " + pessoas[i].getLastName());
			System.out.println("Nome de referencia: " + pessoas[i].getLastName() + ", " + pessoas[i].getFirstName().toUpperCase());
			System.out.println("Idade: " + pessoas[i].getAge());
			System.out.println("Peso: " + pessoas[i].getWeight());
			System.out.println("Altura: " + pessoas[i].getHeight());
			System.out.printf("IMC: %.2f\n", pessoas[i].getIMC());
			System.out.println("Classificacao corporal: " + pessoas[i].calculateBodyMassRange() + "\n");
		}
		
		sc.close();
	}
}
